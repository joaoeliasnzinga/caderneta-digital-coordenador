package caderneta.service;

import com.grupo.caderneta.repository.RepositorioBase;
import java.security.SecureRandom;
import java.security.spec.KeySpec;
import java.sql.*;
import java.util.*;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/** Regras de negócio e operações de persistência da Caderneta Digital. */
public class SistemaService extends RepositorioBase {
    public record Sessao(int id, String nome, String perfil) {}
    public record AlunoResumo(int id, String numero, String nome, String turma, String encarregado, String telefone) {}
    public record TurmaResumo(int id, String nome, String curso, String classe, String turno) {}
    public record OcorrenciaResumo(int id, String data, String titulo, String descricao, String alunos, String testemunhas, String estado, String professor, String intervenientes, String decisao) {}
    public record Indicadores(int total, int pendentes, int aprovadas, int rejeitadas, int medidasPendentes, int medidasCumpridas) {}
    public record MedidaResumo(int id, int ocorrenciaId, String aluno, String descricao, String prazo, String estado) {}

    public void inicializar() throws Exception {
        try (Connection c = abrirLigacao(); Statement s = c.createStatement()) {
            s.executeUpdate("CREATE TABLE IF NOT EXISTS utilizadores(id INTEGER PRIMARY KEY AUTOINCREMENT,nome TEXT NOT NULL,email TEXT UNIQUE NOT NULL,senha_hash TEXT NOT NULL,perfil TEXT NOT NULL CHECK(perfil IN ('ADMIN','COORDENADOR','PROFESSOR','DIRECCAO')),activo INTEGER NOT NULL DEFAULT 1)");
            s.executeUpdate("CREATE TABLE IF NOT EXISTS turmas(id INTEGER PRIMARY KEY AUTOINCREMENT,nome TEXT NOT NULL UNIQUE,curso TEXT NOT NULL,classe TEXT NOT NULL,turno TEXT NOT NULL)");
            s.executeUpdate("CREATE TABLE IF NOT EXISTS alunos(id INTEGER PRIMARY KEY AUTOINCREMENT,numero TEXT UNIQUE NOT NULL,nome TEXT NOT NULL,turma_id INTEGER NOT NULL,encarregado TEXT,telefone TEXT,activo INTEGER NOT NULL DEFAULT 1,FOREIGN KEY(turma_id) REFERENCES turmas(id))");
            s.executeUpdate("CREATE TABLE IF NOT EXISTS ocorrencias(id INTEGER PRIMARY KEY AUTOINCREMENT,data TEXT NOT NULL,titulo TEXT NOT NULL,descricao TEXT NOT NULL,testemunhas TEXT,intervenientes TEXT,estado TEXT NOT NULL DEFAULT 'PENDENTE',criado_por INTEGER,validado_por INTEGER,validado_em TEXT,decisao TEXT,FOREIGN KEY(criado_por) REFERENCES utilizadores(id),FOREIGN KEY(validado_por) REFERENCES utilizadores(id))");
            s.executeUpdate("CREATE TABLE IF NOT EXISTS ocorrencia_alunos(ocorrencia_id INTEGER NOT NULL,aluno_id INTEGER NOT NULL,PRIMARY KEY(ocorrencia_id,aluno_id),FOREIGN KEY(ocorrencia_id) REFERENCES ocorrencias(id) ON DELETE CASCADE,FOREIGN KEY(aluno_id) REFERENCES alunos(id))");
            s.executeUpdate("CREATE TABLE IF NOT EXISTS medidas(id INTEGER PRIMARY KEY AUTOINCREMENT,ocorrencia_id INTEGER NOT NULL,aluno_id INTEGER NOT NULL,descricao TEXT NOT NULL,prazo TEXT,estado TEXT NOT NULL DEFAULT 'PENDENTE',observacao TEXT,FOREIGN KEY(ocorrencia_id) REFERENCES ocorrencias(id) ON DELETE CASCADE,FOREIGN KEY(aluno_id) REFERENCES alunos(id))");
            s.executeUpdate("CREATE TABLE IF NOT EXISTS contactos(id INTEGER PRIMARY KEY AUTOINCREMENT,aluno_id INTEGER NOT NULL,data TEXT NOT NULL,canal TEXT NOT NULL,descricao TEXT NOT NULL,resultado TEXT,FOREIGN KEY(aluno_id) REFERENCES alunos(id))");
            s.executeUpdate("CREATE TABLE IF NOT EXISTS reunioes(id INTEGER PRIMARY KEY AUTOINCREMENT,aluno_id INTEGER,data TEXT NOT NULL,assunto TEXT NOT NULL,estado TEXT NOT NULL DEFAULT 'AGENDADA',FOREIGN KEY(aluno_id) REFERENCES alunos(id))");
        }
        migrarEstrutura();
        if (contar("utilizadores") == 0) {
            criarUtilizador("Administrador", "admin@caderneta.local", "admin123", "ADMIN");
            criarUtilizador("Coordenador de Turno", "coordenador@caderneta.local", "coord123", "COORDENADOR");
            criarUtilizador("Professor de Demonstração", "professor@caderneta.local", "prof123", "PROFESSOR");
            criarUtilizador("Direcção", "direccao@caderneta.local", "direc123", "DIRECCAO");
        } else if (!existeEmail("direccao@caderneta.local")) {
            criarUtilizador("Direcção", "direccao@caderneta.local", "direc123", "DIRECCAO");
        }
        if (contar("turmas") == 0) {
            criarTurma("10.ª Informática A", "Informática", "10.ª", "Manhã");
            criarTurma("11.ª Electrónica B", "Electrónica", "11.ª", "Tarde");
        }
        if (contar("alunos") == 0) {
            List<TurmaResumo> amostras = turmas();
            int turmaManha = amostras.get(0).id();
            int turmaTarde = amostras.size() > 1 ? amostras.get(1).id() : turmaManha;
            criarAluno("AL-001", "Mateus António (teste)", turmaManha, "Rosa António", "900000001");
            criarAluno("AL-002", "Lina Manuel (teste)", turmaManha, "Paulo Manuel", "900000002");
            criarAluno("AL-003", "Dário Manuel (teste)", turmaTarde, "Ana Manuel", "900000003");
        }
    }
    private boolean existeEmail(String email) throws SQLException { try(Connection c=abrirLigacao();PreparedStatement p=c.prepareStatement("SELECT 1 FROM utilizadores WHERE email=?")){p.setString(1,email);try(ResultSet r=p.executeQuery()){return r.next();}} }
    private void migrarEstrutura() throws SQLException {
        try(Connection c=abrirLigacao();Statement s=c.createStatement()) {
            // Acrescenta os campos de validação sem apagar dados de instalações anteriores.
            Set<String> cols=new HashSet<>(); try(ResultSet r=s.executeQuery("PRAGMA table_info(ocorrencias)")){while(r.next())cols.add(r.getString("name"));}
            if(!cols.contains("validado_por"))s.executeUpdate("ALTER TABLE ocorrencias ADD COLUMN validado_por INTEGER REFERENCES utilizadores(id)");
            if(!cols.contains("validado_em"))s.executeUpdate("ALTER TABLE ocorrencias ADD COLUMN validado_em TEXT");
            if(!cols.contains("decisao"))s.executeUpdate("ALTER TABLE ocorrencias ADD COLUMN decisao TEXT");
            s.executeUpdate("UPDATE ocorrencias SET estado='PENDENTE' WHERE estado='ABERTA'");
            // Permite o novo perfil DIRECCAO em bases de dados criadas pela versão anterior.
            String ddl=""; try(ResultSet r=s.executeQuery("SELECT sql FROM sqlite_master WHERE type='table' AND name='utilizadores'")){if(r.next())ddl=r.getString(1);}
            if(!ddl.contains("DIRECCAO")) {
                s.executeUpdate("PRAGMA foreign_keys=OFF");
                s.executeUpdate("PRAGMA legacy_alter_table=ON");
                s.executeUpdate("ALTER TABLE utilizadores RENAME TO utilizadores_antigos");
                s.executeUpdate("CREATE TABLE utilizadores(id INTEGER PRIMARY KEY AUTOINCREMENT,nome TEXT NOT NULL,email TEXT UNIQUE NOT NULL,senha_hash TEXT NOT NULL,perfil TEXT NOT NULL CHECK(perfil IN ('ADMIN','COORDENADOR','PROFESSOR','DIRECCAO')),activo INTEGER NOT NULL DEFAULT 1)");
                s.executeUpdate("INSERT INTO utilizadores(id,nome,email,senha_hash,perfil,activo) SELECT id,nome,email,senha_hash,perfil,activo FROM utilizadores_antigos");
                s.executeUpdate("DROP TABLE utilizadores_antigos");
                s.executeUpdate("PRAGMA legacy_alter_table=OFF");
                s.executeUpdate("PRAGMA foreign_keys=ON");
            }
        }
    }
    private int contar(String tabela) throws SQLException { try(Connection c=abrirLigacao();Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT COUNT(*) FROM "+tabela)){return r.next()?r.getInt(1):0;} }
    private int primeiroId(String tabela) throws SQLException {try(Connection c=abrirLigacao();Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT id FROM "+tabela+" ORDER BY id LIMIT 1")){return r.next()?r.getInt(1):1;}}
    private String hash(String password, byte[] salt) throws Exception { KeySpec spec=new PBEKeySpec(password.toCharArray(),salt,120000,256); byte[] b=SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded(); return Base64.getEncoder().encodeToString(b); }
    private String saltHash(String password) throws Exception {byte[] salt=new byte[16];new SecureRandom().nextBytes(salt);return Base64.getEncoder().encodeToString(salt)+":"+hash(password,salt);}
    private boolean verificar(String password,String stored) throws Exception {String[] p=stored.split(":");return p.length==2 && java.security.MessageDigest.isEqual(Base64.getDecoder().decode(p[1]),Base64.getDecoder().decode(hash(password,Base64.getDecoder().decode(p[0]))));}
    public void criarUtilizador(String nome,String email,String senha,String perfil) throws Exception {try(Connection c=abrirLigacao();PreparedStatement p=c.prepareStatement("INSERT INTO utilizadores(nome,email,senha_hash,perfil) VALUES(?,?,?,?)")){p.setString(1,nome);p.setString(2,email.toLowerCase());p.setString(3,saltHash(senha));p.setString(4,perfil);p.executeUpdate();}}
    
    public void desactivarUtilizador(int id) throws SQLException {
    try (Connection c = abrirLigacao()) {

        // Impedir a desactivação do último administrador activo
        try (PreparedStatement p = c.prepareStatement(
                "SELECT perfil FROM utilizadores WHERE id=? AND activo=1")) {

            p.setInt(1, id);

            try (ResultSet r = p.executeQuery()) {
                if (!r.next()) {
                    throw new SQLException("Utilizador não encontrado ou já inactivo.");
                }

                if ("ADMIN".equals(r.getString("perfil"))) {
                    try (Statement s = c.createStatement();
                         ResultSet admins = s.executeQuery(
                             "SELECT COUNT(*) FROM utilizadores WHERE perfil='ADMIN' AND activo=1")) {

                        if (admins.next() && admins.getInt(1) <= 1) {
                            throw new SQLException(
                                "Não é possível desactivar o último administrador."
                            );
                        }
                    }
                }
            }
        }

        // Desactivar a conta sem apagar o histórico
        try (PreparedStatement p = c.prepareStatement(
                "UPDATE utilizadores SET activo=0 WHERE id=?")) {

            p.setInt(1, id);
            p.executeUpdate();
        }
    }
}
    
public List<String[]> listarUtilizadores() throws SQLException {
    List<String[]> lista = new ArrayList<>();

    String sql = """
        SELECT id, nome, email, perfil, activo
        FROM utilizadores
        ORDER BY id DESC
        """;

    try (Connection c = abrirLigacao();
         PreparedStatement p = c.prepareStatement(sql);
         ResultSet r = p.executeQuery()) {

        while (r.next()) {
            String[] utilizador = {
                String.valueOf(r.getInt("id")),
                r.getString("nome"),
                r.getString("email"),
                r.getString("perfil"),
                r.getInt("activo") == 1 ? "Activo" : "Inactivo"
            };

            lista.add(utilizador);
        }
    }

    return lista;
}

    public Sessao autenticar(String email,String senha) throws Exception {try(Connection c=abrirLigacao();PreparedStatement p=c.prepareStatement("SELECT id,nome,perfil,senha_hash FROM utilizadores WHERE email=? AND activo=1")){p.setString(1,email.toLowerCase());try(ResultSet r=p.executeQuery()){if(r.next()&&verificar(senha,r.getString(4)))return new Sessao(r.getInt(1),r.getString(2),r.getString(3));}}return null;}
    public void criarTurma(String nome,String curso,String classe,String turno)throws SQLException{try(Connection c=abrirLigacao();PreparedStatement p=c.prepareStatement("INSERT INTO turmas(nome,curso,classe,turno) VALUES(?,?,?,?)")){p.setString(1,nome);p.setString(2,curso);p.setString(3,classe);p.setString(4,turno);p.executeUpdate();}}
    public List<TurmaResumo> turmas()throws SQLException{List<TurmaResumo> l=new ArrayList<>();try(Connection c=abrirLigacao();Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT * FROM turmas ORDER BY nome")){while(r.next())l.add(new TurmaResumo(r.getInt("id"),r.getString("nome"),r.getString("curso"),r.getString("classe"),r.getString("turno")));}return l;}
    public void criarAluno(String numero,String nome,int turma,String encarregado,String telefone)throws SQLException{try(Connection c=abrirLigacao();PreparedStatement p=c.prepareStatement("INSERT INTO alunos(numero,nome,turma_id,encarregado,telefone) VALUES(?,?,?,?,?)")){p.setString(1,numero);p.setString(2,nome);p.setInt(3,turma);p.setString(4,encarregado);p.setString(5,telefone);p.executeUpdate();}}
    public List<AlunoResumo> alunos()throws SQLException{List<AlunoResumo> l=new ArrayList<>();String q="SELECT a.id,a.numero,a.nome,t.nome,a.encarregado,a.telefone FROM alunos a JOIN turmas t ON t.id=a.turma_id WHERE a.activo=1 ORDER BY a.nome";try(Connection c=abrirLigacao();Statement s=c.createStatement();ResultSet r=s.executeQuery(q)){while(r.next())l.add(new AlunoResumo(r.getInt(1),r.getString(2),r.getString(3),r.getString(4),r.getString(5),r.getString(6)));}return l;}
    public void criarOcorrencia(String data, String titulo, String descricao, String testemunhas,
                                String intervenientes, String ids, int autor) throws Exception {
        if (ids == null || ids.isBlank()) throw new IllegalArgumentException("Seleccione pelo menos um aluno.");
        String[] alunos = ids.split(",");
        try (Connection c = abrirLigacao()) {
            c.setAutoCommit(false);
            try {
                int id;
                try (PreparedStatement p = c.prepareStatement(
                        "INSERT INTO ocorrencias(data,titulo,descricao,testemunhas,intervenientes,criado_por) VALUES(?,?,?,?,?,?)",
                        Statement.RETURN_GENERATED_KEYS)) {
                    p.setString(1, data); p.setString(2, titulo); p.setString(3, descricao);
                    p.setString(4, testemunhas); p.setString(5, intervenientes); p.setInt(6, autor);
                    p.executeUpdate();
                    try (ResultSet keys = p.getGeneratedKeys()) {
                        if (!keys.next()) throw new SQLException("Não foi possível criar a ocorrência.");
                        id = keys.getInt(1);
                    }
                }
                try (PreparedStatement a = c.prepareStatement(
                        "INSERT INTO ocorrencia_alunos(ocorrencia_id,aluno_id) VALUES(?,?)")) {
                    for (String aluno : alunos) {
                        a.setInt(1, id); a.setInt(2, Integer.parseInt(aluno.trim())); a.addBatch();
                    }
                    a.executeBatch();
                }
                c.commit();
            } catch (Exception e) { c.rollback(); throw e; }
            finally { c.setAutoCommit(true); }
        }
    }
    public List<OcorrenciaResumo> ocorrencias(int utilizadorId, String perfil)throws SQLException{
        List<OcorrenciaResumo> l=new ArrayList<>();
        String filtro=perfil.equals("PROFESSOR")?" WHERE o.criado_por=?":"";
        String q="SELECT o.id,o.data,o.titulo,o.descricao,COALESCE(GROUP_CONCAT(a.nome, ', '),'Sem alunos'),o.testemunhas,o.estado,COALESCE(u.nome,'Utilizador não identificado'),o.intervenientes,COALESCE(o.decisao,'') FROM ocorrencias o LEFT JOIN ocorrencia_alunos oa ON oa.ocorrencia_id=o.id LEFT JOIN alunos a ON a.id=oa.aluno_id LEFT JOIN utilizadores u ON u.id=o.criado_por"+filtro+" GROUP BY o.id ORDER BY o.data DESC,o.id DESC";
        try(Connection c=abrirLigacao();PreparedStatement p=c.prepareStatement(q)){if(perfil.equals("PROFESSOR"))p.setInt(1,utilizadorId);try(ResultSet r=p.executeQuery()){while(r.next())l.add(new OcorrenciaResumo(r.getInt(1),r.getString(2),r.getString(3),r.getString(4),r.getString(5),r.getString(6),r.getString(7),r.getString(8),r.getString(9),r.getString(10)));}}
        return l;
    }
    public void validarOcorrencia(int id,int coordenadorId,String estado,String decisao)throws SQLException{
        if(!Set.of("APROVADA","REJEITADA").contains(estado))throw new IllegalArgumentException("Escolha aprovar ou rejeitar a ocorrência.");
        try(Connection c=abrirLigacao();PreparedStatement p=c.prepareStatement("UPDATE ocorrencias SET estado=?,validado_por=?,validado_em=CURRENT_TIMESTAMP,decisao=? WHERE id=? AND estado='PENDENTE'")){
            p.setString(1,estado);p.setInt(2,coordenadorId);p.setString(3,decisao);p.setInt(4,id);
            if(p.executeUpdate()==0)throw new IllegalArgumentException("A ocorrência não existe ou já foi validada.");
        }
    }
    public List<String[]> relatorioPorTurma()throws SQLException{
        List<String[]> linhas=new ArrayList<>();
        String q="SELECT t.nome,COUNT(DISTINCT o.id) FROM turmas t LEFT JOIN alunos a ON a.turma_id=t.id LEFT JOIN ocorrencia_alunos oa ON oa.aluno_id=a.id LEFT JOIN ocorrencias o ON o.id=oa.ocorrencia_id GROUP BY t.id,t.nome ORDER BY t.nome";
        try(Connection c=abrirLigacao();Statement s=c.createStatement();ResultSet r=s.executeQuery(q)){while(r.next())linhas.add(new String[]{r.getString(1),String.valueOf(r.getInt(2))});}
        return linhas;
    }
    public Indicadores indicadores()throws SQLException{
        try(Connection c=abrirLigacao();Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT (SELECT COUNT(*) FROM ocorrencias),(SELECT COUNT(*) FROM ocorrencias WHERE estado='PENDENTE'),(SELECT COUNT(*) FROM ocorrencias WHERE estado='APROVADA'),(SELECT COUNT(*) FROM ocorrencias WHERE estado='REJEITADA'),(SELECT COUNT(*) FROM medidas WHERE estado IN ('PENDENTE','EM CURSO')),(SELECT COUNT(*) FROM medidas WHERE estado='CUMPRIDA')")){
            r.next();return new Indicadores(r.getInt(1),r.getInt(2),r.getInt(3),r.getInt(4),r.getInt(5),r.getInt(6));
        }
    }
    public void criarMedida(int ocorrencia,int aluno,String descricao,String prazo)throws SQLException{
        if (descricao == null || descricao.isBlank()) throw new IllegalArgumentException("Descreva a medida aplicada.");
        try(Connection c=abrirLigacao()){
            try(PreparedStatement validarEstado=c.prepareStatement("SELECT estado FROM ocorrencias WHERE id=?")){
                validarEstado.setInt(1,ocorrencia);
                try(ResultSet r=validarEstado.executeQuery()){
                    if(!r.next() || !"APROVADA".equals(r.getString(1))) throw new IllegalArgumentException("Só é possível registar medidas em ocorrências aprovadas pelo Coordenador.");
                }
            }
            // Uma medida só pode ser aplicada a um aluno que esteja associado à ocorrência escolhida.
            try(PreparedStatement validar=c.prepareStatement("SELECT 1 FROM ocorrencia_alunos WHERE ocorrencia_id=? AND aluno_id=?")){
                validar.setInt(1,ocorrencia); validar.setInt(2,aluno);
                try(ResultSet r=validar.executeQuery()){
                    if(!r.next()) throw new IllegalArgumentException("O aluno seleccionado não está associado a esta ocorrência.");
                }
            }
            try(PreparedStatement p=c.prepareStatement("INSERT INTO medidas(ocorrencia_id,aluno_id,descricao,prazo) VALUES(?,?,?,?)")){
                p.setInt(1,ocorrencia);p.setInt(2,aluno);p.setString(3,descricao.trim());p.setString(4,prazo);p.executeUpdate();
            }
        }
    }
    public void actualizarMedida(int id,String estado,String obs)throws SQLException{
        Set<String> estados=Set.of("PENDENTE","EM CURSO","CUMPRIDA","NÃO CUMPRIDA");
        if(!estados.contains(estado)) throw new IllegalArgumentException("Seleccione um estado de acompanhamento válido.");
        try(Connection c=abrirLigacao();PreparedStatement p=c.prepareStatement("UPDATE medidas SET estado=?,observacao=? WHERE id=?")){
            p.setString(1,estado);p.setString(2,obs);p.setInt(3,id);
            if(p.executeUpdate()==0) throw new IllegalArgumentException("Não foi encontrada uma medida com esse número.");
        }
    }
    public List<MedidaResumo> medidas()throws SQLException{List<MedidaResumo> l=new ArrayList<>();String q="SELECT m.id,m.ocorrencia_id,a.nome,m.descricao,m.prazo,m.estado FROM medidas m JOIN alunos a ON a.id=m.aluno_id ORDER BY m.id DESC";try(Connection c=abrirLigacao();Statement s=c.createStatement();ResultSet r=s.executeQuery(q)){while(r.next())l.add(new MedidaResumo(r.getInt(1),r.getInt(2),r.getString(3),r.getString(4),r.getString(5),r.getString(6)));}return l;}
    public List<String[]> historico(int aluno)throws SQLException{
        List<String[]> l=new ArrayList<>();
        String q="SELECT o.data,o.titulo,o.descricao,o.estado, " +
                 "COALESCE((SELECT GROUP_CONCAT(m.descricao || ' [' || m.estado || ']', '; ') FROM medidas m WHERE m.ocorrencia_id=o.id AND m.aluno_id=oa.aluno_id),'Sem medidas registadas') " +
                 "FROM ocorrencias o JOIN ocorrencia_alunos oa ON oa.ocorrencia_id=o.id " +
                 "WHERE oa.aluno_id=? ORDER BY o.data DESC,o.id DESC";
        try(Connection c=abrirLigacao();PreparedStatement p=c.prepareStatement(q)){
            p.setInt(1,aluno);
            try(ResultSet r=p.executeQuery()){
                while(r.next()) l.add(new String[]{r.getString(1),r.getString(2),r.getString(3),r.getString(4),r.getString(5)});
            }
        }
        return l;
    }
    public void registarContacto(int aluno,String data,String canal,String descricao,String resultado)throws SQLException{try(Connection c=abrirLigacao();PreparedStatement p=c.prepareStatement("INSERT INTO contactos(aluno_id,data,canal,descricao,resultado) VALUES(?,?,?,?,?)")){p.setInt(1,aluno);p.setString(2,data);p.setString(3,canal);p.setString(4,descricao);p.setString(5,resultado);p.executeUpdate();}}
    public void agendarReuniao(int aluno,String data,String assunto)throws SQLException{try(Connection c=abrirLigacao();PreparedStatement p=c.prepareStatement("INSERT INTO reunioes(aluno_id,data,assunto) VALUES(?,?,?)")){p.setInt(1,aluno);p.setString(2,data);p.setString(3,assunto);p.executeUpdate();}}
    public int total(String tabela)throws SQLException{return contar(tabela);}
}
