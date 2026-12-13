package caderneta;

import caderneta.service.SistemaService;
import caderneta.service.SistemaService.*;
import com.sun.net.httpserver.*;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/** Ponto de entrada. Servidor HTTP leve, sem necessidade de instalar um servidor web externo. */
public class Main {
    private static final SistemaService service = new SistemaService();
    private static final Map<String,Sessao> SESSOES = new ConcurrentHashMap<>();
    private static final String CSS = "src/main/resources/web/style.css";

    public static void main(String[] args) throws Exception {
        service.inicializar();
        int port = Integer.parseInt(System.getenv().getOrDefault("PORT", "8080"));
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/", Main::handle);
        server.setExecutor(java.util.concurrent.Executors.newCachedThreadPool());
        server.start();
        System.out.println("Caderneta Digital disponível em http://localhost:" + port);
        System.out.println("A primeira execução cria contas de demonstração. Consulte o README.");
    }

    private static void handle(HttpExchange ex) throws IOException {
        try {
            String path=ex.getRequestURI().getPath();
            if(path.equals("/style.css")){send(ex,200,"text/css; charset=utf-8",Files.readString(Path.of(CSS)));return;}
            Map<String,String> f = parse(ex);
            Sessao user = sessao(ex);
            if(path.equals("/login") && ex.getRequestMethod().equals("POST")){
                Sessao s=service.autenticar(f.getOrDefault("email",""),f.getOrDefault("senha",""));
                if(s==null){send(ex,401,"text/html; charset=utf-8",login("Os dados introduzidos não estão correctos. Confirme o e-mail e a palavra-passe."));return;}
                String token=UUID.randomUUID().toString();SESSOES.put(token,s);ex.getResponseHeaders().add("Set-Cookie","CD_SESSION="+token+"; Path=/; HttpOnly; SameSite=Lax");redirect(ex,"/");return;
            }
            if(path.equals("/logout")){String token=cookie(ex,"CD_SESSION");if(token!=null)SESSOES.remove(token);ex.getResponseHeaders().add("Set-Cookie","CD_SESSION=; Path=/; Max-Age=0; HttpOnly; SameSite=Lax");redirect(ex,"/login");return;}
            if(path.equals("/login")){send(ex,200,"text/html; charset=utf-8",login(null));return;}
            if(user==null){redirect(ex,"/login");return;}
            if(ex.getRequestMethod().equals("POST")){
                if(path.equals("/utilizadores/criar")){exigir(user,"ADMIN");service.criarUtilizador(req(f,"nome"),req(f,"email"),req(f,"senha"),req(f,"perfil"));redirect(ex,"/utilizadores?ok=Utilizador+criado");return;}
                if(path.equals("/utilizadores/desactivar")) {
    exigir(user, "ADMIN");

    int id = Integer.parseInt(req(f, "id"));

    // Impedir que o administrador desactive a própria conta
    if (id == user.id()) {
        throw new SecurityException();
    }

    service.desactivarUtilizador(id);

    redirect(ex, "/utilizadores?ok=Conta+desactivada");
    return;
}
                if(path.equals("/turmas/criar")){exigir(user,"COORDENADOR");service.criarTurma(req(f,"nome"),req(f,"curso"),req(f,"classe"),req(f,"turno"));redirect(ex,"/turmas?ok=Turma+registada");return;}
                if(path.equals("/alunos/criar")){exigir(user,"COORDENADOR");service.criarAluno(req(f,"numero"),req(f,"nome"),Integer.parseInt(req(f,"turma")),f.get("encarregado"),f.get("telefone"));redirect(ex,"/alunos?ok=Aluno+registado");return;}
                if(path.equals("/ocorrencias/criar")){exigir(user,"COORDENADOR","PROFESSOR");service.criarOcorrencia(req(f,"data"),req(f,"titulo"),req(f,"descricao"),f.get("testemunhas"),f.get("intervenientes"),f.getOrDefault("alunos",""),user.id());redirect(ex,"/ocorrencias?ok=Ocorrência+submetida+para+validação");return;}
                if(path.equals("/ocorrencias/validar")){exigir(user,"COORDENADOR");service.validarOcorrencia(Integer.parseInt(req(f,"id")),user.id(),req(f,"estado"),f.get("decisao"));redirect(ex,"/ocorrencias?ok=Decisão+registada");return;}
                if(path.equals("/medidas/criar")){exigir(user,"COORDENADOR");service.criarMedida(Integer.parseInt(req(f,"ocorrencia")),Integer.parseInt(req(f,"aluno")),req(f,"descricao"),f.get("prazo"));redirect(ex,"/medidas?ok=Medida+registada");return;}
                if(path.equals("/medidas/actualizar")){exigir(user,"COORDENADOR");service.actualizarMedida(Integer.parseInt(req(f,"id")),req(f,"estado"),f.get("observacao"));redirect(ex,"/medidas?ok=Estado+actualizado");return;}
                if(path.equals("/contactos/criar")){exigir(user,"COORDENADOR");service.registarContacto(Integer.parseInt(req(f,"aluno")),req(f,"data"),req(f,"canal"),req(f,"descricao"),f.get("resultado"));redirect(ex,"/contactos?ok=Contacto+registado");return;}
                if(path.equals("/reunioes/criar")){exigir(user,"COORDENADOR");service.agendarReuniao(Integer.parseInt(req(f,"aluno")),req(f,"data"),req(f,"assunto"));redirect(ex,"/reunioes?ok=Reunião+agendada");return;}
            }
            String body=switch(path){
                case "/" -> dashboard(user);
                case "/turmas" -> turmas(user,ex.getRequestURI().getRawQuery());
                case "/alunos" -> alunos(user,ex.getRequestURI().getRawQuery());
                case "/ocorrencias" -> ocorrencias(user,ex.getRequestURI().getRawQuery());
                case "/medidas" -> medidas(user,ex.getRequestURI().getRawQuery());
                case "/historico" -> historico(user,ex.getRequestURI().getRawQuery());
                case "/contactos" -> contactos(user);
                case "/reunioes" -> reunioes(user,ex.getRequestURI().getRawQuery());
                case "/utilizadores" -> utilizadores(user,ex.getRequestURI().getRawQuery());
                case "/relatorios" -> relatorios(user);
                default -> page(user,"Página não encontrada","<section class='panel'><h2>Não encontrámos esta página</h2><a href='/'>Voltar ao início</a></section>");
            };
            send(ex,200,"text/html; charset=utf-8",body);
        } catch(SecurityException e){send(ex,403,"text/html; charset=utf-8",page(sessao(ex),"Acesso não permitido","<section class='panel'><h2>Não tem permissão para esta operação.</h2><a href='/'>Voltar</a></section>"));}
          catch(Exception e){String msg=esc(e.getMessage()==null?"Verifique os dados e tente novamente.":e.getMessage());send(ex,400,"text/html; charset=utf-8",page(sessao(ex),"Não foi possível concluir","<section class='panel error'><h2>Não foi possível guardar os dados</h2><p>"+msg+"</p><a href='javascript:history.back()'>Voltar e corrigir</a></section>"));}
    }
    private static void exigir(Sessao s,String... perfis){for(String p:perfis)if(s.perfil().equals(p))return;throw new SecurityException();}
    private static Sessao sessao(HttpExchange e){String t=cookie(e,"CD_SESSION");return t==null?null:SESSOES.get(t);}
    private static String cookie(HttpExchange e,String name){String h=e.getRequestHeaders().getFirst("Cookie");if(h==null)return null;for(String c:h.split(";")){String[] p=c.trim().split("=",2);if(p.length==2&&p[0].equals(name))return p[1];}return null;}
    private static Map<String,String> parse(HttpExchange e)throws IOException{Map<String,String> m=new HashMap<>();if(e.getRequestMethod().equals("POST")){String b=new String(e.getRequestBody().readAllBytes(),StandardCharsets.UTF_8);for(String pair:b.split("&")){String[] p=pair.split("=",2);if(p.length==2){String k=URLDecoder.decode(p[0],StandardCharsets.UTF_8),v=URLDecoder.decode(p[1],StandardCharsets.UTF_8);m.merge(k,v,(a,z)->a+","+z);}}}return m;}
    private static String req(Map<String,String> f,String k){String v=f.get(k);if(v==null||v.isBlank())throw new IllegalArgumentException("Preencha o campo: "+k+".");return v.trim();}
    private static void send(HttpExchange e,int code,String type,String body)throws IOException{byte[] b=body.getBytes(StandardCharsets.UTF_8);e.getResponseHeaders().set("Content-Type",type);e.getResponseHeaders().set("X-Content-Type-Options","nosniff");e.getResponseHeaders().set("X-Frame-Options","DENY");e.sendResponseHeaders(code,b.length);try(OutputStream o=e.getResponseBody()){o.write(b);}}
    private static void redirect(HttpExchange e,String to)throws IOException{e.getResponseHeaders().add("Location",to);e.sendResponseHeaders(303,-1);e.close();}
    private static String esc(String s){if(s==null)return "";return s.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;").replace("\"","&quot;").replace("'","&#39;");}
    private static String login(String error){return """
      <!doctype html><html lang='pt'><head><meta charset='utf-8'><meta name='viewport' content='width=device-width,initial-scale=1'><title>Entrar · Caderneta Digital</title><link rel='stylesheet' href='/style.css'></head><body class='login-bg'><main class='login-card'><div class='brand-mark'>CD</div><p class='eyebrow'>CADERNETA DIGITAL</p><h1>Bem-vindo de volta</h1><p class='muted'>Entre para acompanhar a vida escolar com tudo organizado.</p>
      """+(error==null?"":"<div class='notice error'>"+esc(error)+"</div>")+"<form method='post' action='/login'><label for='email'>E-mail</label><input id='email' name='email' type='email' required autocomplete='username' placeholder='nome@escola.ao'><label for='senha'>Palavra-passe</label><input id='senha' name='senha' type='password' required autocomplete='current-password' placeholder='A sua palavra-passe'><button class='btn primary full' type='submit'>Entrar na caderneta</button></form><p class='tiny muted'>Ambiente académico de demonstração · Utilize uma conta de teste indicada no README.</p></main></body></html>";}
    private static String page(Sessao u,String title,String content){String nav="<a href='/'>Visão geral</a>"+(Set.of("COORDENADOR","PROFESSOR").contains(u.perfil())?"<a href='/alunos'>Alunos</a><a href='/ocorrencias'>Ocorrências</a>":"")+(u.perfil().equals("COORDENADOR")?"<a href='/turmas'>Turmas</a><a href='/medidas'>Medidas</a><a href='/contactos'>Contactos</a><a href='/reunioes'>Reuniões</a><a href='/relatorios'>Relatórios</a>":"")+(u.perfil().equals("DIRECCAO")?"<a href='/relatorios'>Relatórios e indicadores</a>":"")+(u.perfil().equals("ADMIN")?"<a href='/utilizadores'>Utilizadores</a>":"");return "<!doctype html><html lang='pt'><head><meta charset='utf-8'><meta name='viewport' content='width=device-width,initial-scale=1'><title>"+esc(title)+" · Caderneta Digital</title><link rel='stylesheet' href='/style.css'></head><body><aside class='sidebar'><div class='brand'><span class='brand-mark small'>CD</span><span><b>Caderneta</b><small>Digital escolar</small></span></div><nav>"+nav+"</nav><div class='side-bottom'><span class='avatar'>"+esc(u.nome().substring(0,1).toUpperCase())+"</span><span><b>"+esc(u.nome())+"</b><small>"+esc(u.perfil())+"</small></span><a class='logout' href='/logout' aria-label='Terminar sessão'>↗</a></div></aside><main class='main'><header class='topbar'><div><p class='eyebrow'>ÁREA DE TRABALHO</p><h1>"+esc(title)+"</h1></div><div class='user-pill'>"+esc(u.nome())+"</div></header><div class='content'>"+content+"</div><footer>Feita para facilitar o acompanhamento dos alunos. <span>Dados fictícios para demonstração.</span></footer></main></body></html>";}
    private static String ok(HttpExchangeDummy d){return "";}
    private static String notice(String query){if(query==null||!query.contains("ok="))return "";try{return "<div class='notice success'>"+esc(URLDecoder.decode(query.substring(query.indexOf("ok=")+3),StandardCharsets.UTF_8))+".</div>";}catch(Exception e){return "";}}
    private static String dashboard(Sessao u)throws Exception{
        StringBuilder c=new StringBuilder("<section class='welcome'><div><p class='eyebrow'>OLÁ, "+esc(u.nome().toUpperCase())+"</p><h2>Bem-vindo à Caderneta Digital.</h2><p>"+switch(u.perfil()){case "ADMIN"->"Gira as contas e os perfis de acesso. Para relatórios, solicite-os ao Coordenador.";case "DIRECCAO"->"Consulte os relatórios e indicadores preparados pelo Coordenador.";case "PROFESSOR"->"Registe ocorrências e acompanhe apenas os registos que submeteu.";default->"Acompanhe ocorrências, valide registos e organize a informação escolar.";}+"</p></div><div class='welcome-icon'>✦</div></section>");
        if(u.perfil().equals("ADMIN"))c.append("<section class='panel'><h2>Gestão de acessos</h2><p>O Administrador gere apenas utilizadores e contas. Para obter relatórios, deve solicitar a informação ao Coordenador de Turno.</p><a class='btn primary' href='/utilizadores'>Gerir utilizadores</a></section>");
        else if(u.perfil().equals("DIRECCAO"))c.append("<section class='panel'><h2>Relatórios institucionais</h2><p>Consulte os totais de ocorrências e o estado das medidas.</p><a class='btn primary' href='/relatorios'>Abrir relatórios e indicadores</a></section>");
        else c.append("<section class='stats'><article><span>Turmas</span><strong>"+service.total("turmas")+"</strong></article><article><span>Alunos</span><strong>"+service.total("alunos")+"</strong></article><article><span>Ocorrências visíveis</span><strong>"+service.ocorrencias(u.id(),u.perfil()).size()+"</strong></article><article><span>Medidas</span><strong>"+service.total("medidas")+"</strong></article></section><section class='panel'><h2>Atalhos</h2><div class='quick-grid'><a href='/ocorrencias'><b>＋</b><span><strong>Ocorrências</strong><small>Consultar ou registar</small></span>→</a><a href='/alunos'><b>⌕</b><span><strong>Alunos</strong><small>Consultar registos</small></span>→</a>"+(u.perfil().equals("COORDENADOR")?"<a href='/medidas'><b>✓</b><span><strong>Medidas</strong><small>Acompanhar decisões</small></span>→</a><a href='/relatorios'><b>▤</b><span><strong>Relatórios</strong><small>Consultar indicadores</small></span>→</a>":"")+"</div></section>");
        return page(u,"Visão geral",c.toString());
    }
    private static String turmas(Sessao u,String query)throws Exception{exigir(u,"COORDENADOR");StringBuilder b=new StringBuilder(notice(query));b.append("<div class='columns'><section class='panel'><div class='panel-head'><div><p class='eyebrow'>ORGANIZAÇÃO</p><h2>Turmas registadas</h2></div><span class='count'>"+service.turmas().size()+"</span></div><div class='table-wrap'><table><thead><tr><th>Turma</th><th>Curso</th><th>Classe</th><th>Turno</th></tr></thead><tbody>");for(var t:service.turmas())b.append("<tr><td><b>"+esc(t.nome())+"</b></td><td>"+esc(t.curso())+"</td><td>"+esc(t.classe())+"</td><td>"+esc(t.turno())+"</td></tr>");b.append("</tbody></table></div></section>");if(u.perfil().equals("COORDENADOR"))b.append("<section class='panel form-panel'><p class='eyebrow'>NOVA TURMA</p><h2>Adicionar turma</h2><form method='post' action='/turmas/criar'>"+field("Nome da turma","nome","Ex.: 12.ª Informática A")+field("Curso","curso","Ex.: Informática")+field("Classe","classe","Ex.: 12.ª")+"<label for='turno'>Turno</label><select id='turno' name='turno'><option>Manhã</option><option>Tarde</option><option>Noite</option></select><button class='btn primary'>Guardar turma</button></form></section>");b.append("</div>");return page(u,"Turmas",b.toString());}
    private static String queryHolder="";
    private static String alunos(Sessao u,String query)throws Exception{exigir(u,"COORDENADOR","PROFESSOR");StringBuilder b=new StringBuilder(notice(query)+"<div class='columns'><section class='panel'><div class='panel-head'><div><p class='eyebrow'>ALUNOS</p><h2>Lista de alunos</h2></div><span class='count'>"+service.alunos().size()+"</span></div><div class='table-wrap'><table><thead><tr><th>N.º / Nome</th><th>Turma</th><th>Encarregado</th><th>Histórico</th></tr></thead><tbody>");for(var a:service.alunos())b.append("<tr><td><b>"+esc(a.nome())+"</b><small class='block'>"+esc(a.numero())+"</small></td><td>"+esc(a.turma())+"</td><td>"+esc(a.encarregado())+"</td><td><a href='/historico?id="+a.id()+"'>Abrir →</a></td></tr>");b.append("</tbody></table></div></section>");if(u.perfil().equals("COORDENADOR")){b.append("<section class='panel form-panel'><p class='eyebrow'>NOVO REGISTO</p><h2>Cadastrar aluno</h2><form method='post' action='/alunos/criar'>"+field("Número de matrícula","numero","Ex.: AL-003")+field("Nome completo","nome","Nome do aluno")+"<label for='turma'>Turma</label><select id='turma' name='turma' required>");for(var t:service.turmas())b.append("<option value='"+t.id()+"'>"+esc(t.nome())+"</option>");b.append("</select>"+field("Encarregado de educação","encarregado","Nome do encarregado")+field("Telefone","telefone","Contacto (opcional)")+"<button class='btn primary'>Guardar aluno</button></form></section>");}b.append("</div>");return page(u,"Alunos",b.toString());}
    private static String ocorrencias(Sessao u,String query)throws Exception{
        exigir(u,"COORDENADOR","PROFESSOR");var lista=service.ocorrencias(u.id(),u.perfil());
        StringBuilder b=new StringBuilder(notice(query)+"<section class='panel'><div class='panel-head'><div><p class='eyebrow'>REGISTOS DISCIPLINARES</p><h2>"+(u.perfil().equals("PROFESSOR")?"As minhas ocorrências":"Todas as ocorrências")+"</h2><p class='muted'>"+(u.perfil().equals("PROFESSOR")?"Só pode consultar os registos que submeteu. Depois da submissão, não podem ser editados nem eliminados.":"Consulte o autor e valide as ocorrências submetidas pelos professores.")+"</p></div><span class='count'>"+lista.size()+"</span></div><div class='table-wrap'><table><thead><tr><th>Data / Ocorrência</th><th>Alunos</th><th>Professor que registou</th><th>Estado</th>"+(u.perfil().equals("COORDENADOR")?"<th>Validação</th>":"")+"</tr></thead><tbody>");
        for(var o:lista){b.append("<tr><td><b>"+esc(o.titulo())+"</b><small class='block'>"+esc(o.data())+"</small><small class='block'>"+esc(o.descricao())+"</small></td><td>"+esc(o.alunos())+"</td><td>"+esc(o.professor())+"</td><td><span class='tag'>"+esc(o.estado())+"</span></td>");
            if(u.perfil().equals("COORDENADOR")){b.append("<td>");if(o.estado().equals("PENDENTE"))b.append("<form method='post' action='/ocorrencias/validar' class='inline-form'><input type='hidden' name='id' value='"+o.id()+"'><select name='estado'><option value='APROVADA'>Aprovar</option><option value='REJEITADA'>Rejeitar</option></select><input name='decisao' placeholder='Observação (opcional)'><button class='btn primary small'>Confirmar</button></form>");else b.append(esc(o.decisao()));b.append("</td>");}b.append("</tr>");
        }b.append("</tbody></table></div></section><section class='panel form-panel wide-form'><p class='eyebrow'>NOVO REGISTO</p><h2>Registar ocorrência</h2><p class='muted'>A ocorrência será submetida para validação do Coordenador. Pode associar vários alunos existentes.</p><form method='post' action='/ocorrencias/criar'><div class='form-grid'>"+field("Data","data",LocalDate.now().toString())+field("Título","titulo","Ex.: Discussão durante o intervalo")+"<div class='span-2'><label for='descricao'>Descrição detalhada</label><textarea id='descricao' name='descricao' required rows='4'></textarea></div><div><label for='alunos'>Alunos envolvidos (pode escolher vários)</label><select id='alunos' name='alunos' multiple required size='5'>");
        for(var a:service.alunos())b.append("<option value='"+a.id()+"'>"+esc(a.nome()+" — "+a.turma())+"</option>");b.append("</select></div><div>"+field("Testemunhas","testemunhas","Professor, funcionário, etc.")+field("Outros intervenientes","intervenientes","Identifique outros intervenientes")+"</div></div><button class='btn primary'>Submeter ocorrência</button></form></section>");return page(u,"Ocorrências",b.toString());
    }
    private static String medidas(Sessao u,String query)throws Exception{exigir(u,"COORDENADOR");StringBuilder b=new StringBuilder(notice(query)+"<div class='columns'><section class='panel'><div class='panel-head'><div><p class='eyebrow'>ACOMPANHAMENTO</p><h2>Medidas aplicadas</h2></div></div><div class='table-wrap'><table><thead><tr><th>Aluno / Ocorrência</th><th>Medida</th><th>Prazo</th><th>Estado</th></tr></thead><tbody>");for(var m:service.medidas())b.append("<tr><td>"+esc(m.aluno())+"<small class='block'>Ocorrência #"+m.ocorrenciaId()+"</small></td><td>"+esc(m.descricao())+"</td><td>"+esc(m.prazo())+"</td><td>"+esc(m.estado())+"</td></tr>");b.append("</tbody></table></div></section><section class='panel form-panel'><p class='eyebrow'>NOVA MEDIDA</p><h2>Registar decisão</h2><form method='post' action='/medidas/criar'><label for='ocorrencia'>Ocorrência</label><select id='ocorrencia' name='ocorrencia' required>");for(var o:service.ocorrencias(u.id(),u.perfil()))if(o.estado().equals("APROVADA"))b.append("<option value='"+o.id()+"'>#"+o.id()+" · "+esc(o.titulo())+"</option>");b.append("</select><label for='aluno'>Aluno</label><select id='aluno' name='aluno' required>");for(var a:service.alunos())b.append("<option value='"+a.id()+"'>"+esc(a.nome())+"</option>");b.append("</select>"+field("Medida / decisão","descricao","Descreva a medida acordada")+field("Prazo de cumprimento","prazo",LocalDate.now().plusDays(7).toString())+"<button class='btn primary'>Guardar medida</button></form><hr><p class='eyebrow'>ACTUALIZAR ACOMPANHAMENTO</p><form method='post' action='/medidas/actualizar'>"+field("Número da medida","id","ID apresentado na lista")+"<label for='estado'>Estado</label><select id='estado' name='estado'><option>PENDENTE</option><option>EM CURSO</option><option>CUMPRIDA</option><option>NÃO CUMPRIDA</option></select>"+field("Observação","observacao","Nota sobre o acompanhamento")+"<button class='btn secondary'>Actualizar estado</button></form></section></div>");return page(u,"Medidas",b.toString());}
    private static String historico(Sessao u,String query)throws Exception{exigir(u,"COORDENADOR");int id=-1;if(query!=null)for(String p:query.split("&")){if(p.startsWith("id="))id=Integer.parseInt(p.substring(3));}StringBuilder b=new StringBuilder("<section class='panel'><p class='eyebrow'>CONSULTA INDIVIDUAL</p><h2>Histórico do aluno</h2><form method='get' action='/historico'><label for='id'>Seleccione o aluno</label><select id='id' name='id'>");for(var a:service.alunos())b.append("<option value='"+a.id()+"' "+(a.id()==id?"selected":"")+">"+esc(a.nome()+" — "+a.turma())+"</option>");b.append("</select><button class='btn primary'>Consultar histórico</button></form></section>");if(id>0){b.append("<section class='panel'><h2>Ocorrências associadas</h2>");var rows=service.historico(id);if(rows.isEmpty())b.append("<p class='muted'>Ainda não existem ocorrências associadas a este aluno.</p>");for(String[] r:rows)b.append("<article class='history-item'><span class='tag'>"+esc(r[3])+"</span><small>"+esc(r[0])+"</small><h3>"+esc(r[1])+"</h3><p>"+esc(r[2])+"</p><p><b>Medidas:</b> "+esc(r[4])+"</p></article>");b.append("</section>");}return page(u,"Histórico individual",b.toString());}
    private static String contactos(Sessao u)throws Exception{exigir(u,"COORDENADOR");StringBuilder b=new StringBuilder("<section class='panel form-panel'><p class='eyebrow'>COMUNICAÇÃO COM A FAMÍLIA</p><h2>Registar contacto com encarregado</h2><form method='post' action='/contactos/criar'><label for='aluno'>Aluno</label><select id='aluno' name='aluno'>");for(var a:service.alunos())b.append("<option value='"+a.id()+"'>"+esc(a.nome())+"</option>");b.append("</select>"+field("Data","data",LocalDate.now().toString())+"<label for='canal'>Canal</label><select id='canal' name='canal'><option>Telefone</option><option>Presencial</option><option>Mensagem</option><option>E-mail</option></select>"+field("Descrição","descricao","Motivo e resumo do contacto")+field("Resultado","resultado","Resultado ou próximo passo")+"<button class='btn primary'>Guardar contacto</button></form></section>");return page(u,"Contactos",b.toString());}
    private static String reunioes(Sessao u,String query)throws Exception{exigir(u,"COORDENADOR");StringBuilder b=new StringBuilder(notice(query)+"<section class='panel form-panel'><p class='eyebrow'>ACOMPANHAMENTO</p><h2>Agendar reunião</h2><form method='post' action='/reunioes/criar'><label for='aluno'>Aluno</label><select id='aluno' name='aluno'>");for(var a:service.alunos())b.append("<option value='"+a.id()+"'>"+esc(a.nome())+"</option>");b.append("</select>"+field("Data da reunião","data",LocalDate.now().plusDays(2).toString())+field("Assunto","assunto","Objectivo da reunião")+"<button class='btn primary'>Agendar reunião</button></form></section>");return page(u,"Reuniões",b.toString());}
    private static String relatorios(Sessao u)throws Exception{
        exigir(u,"COORDENADOR","DIRECCAO");var i=service.indicadores();
        StringBuilder conteudo=new StringBuilder("<section class='stats'><article><span>Total de ocorrências</span><strong>"+i.total()+"</strong></article><article><span>Pendentes de validação</span><strong>"+i.pendentes()+"</strong></article><article><span>Aprovadas</span><strong>"+i.aprovadas()+"</strong></article><article><span>Rejeitadas</span><strong>"+i.rejeitadas()+"</strong></article><article><span>Medidas por cumprir</span><strong>"+i.medidasPendentes()+"</strong></article><article><span>Medidas cumpridas</span><strong>"+i.medidasCumpridas()+"</strong></article></section><section class='panel'><h2>Ocorrências por turma</h2><div class='table-wrap'><table><thead><tr><th>Turma</th><th>Total de ocorrências associadas</th></tr></thead><tbody>");
        for(String[] linha:service.relatorioPorTurma())conteudo.append("<tr><td>"+esc(linha[0])+"</td><td>"+esc(linha[1])+"</td></tr>");
        conteudo.append("</tbody></table></div><p class='muted'>O Coordenador prepara estes dados; a Direcção consulta-os para acompanhamento institucional. Os indicadores são calculados a partir dos registos existentes na base de dados.</p></section>");
        return page(u,"Relatórios e indicadores",conteudo.toString());
    }
   

private static String utilizadores(Sessao u, String query) throws Exception {
    exigir(u, "ADMIN");

    StringBuilder c = new StringBuilder();

    c.append(notice(query));

    c.append("""
        <section class='panel form-panel'>
            <p class='eyebrow'>ACESSO AO SISTEMA</p>
            <h2>Criar utilizador</h2>

            <form method='post' action='/utilizadores/criar'>
        """);

    c.append(field("Nome completo", "nome", "Nome do utilizador"));
    c.append(field("E-mail", "email", "utilizador@escola.ao"));

    c.append("""
        <label for='senha'>Palavra-passe inicial</label>
        <input id='senha' name='senha' type='password'
               minlength='8' required>

        <label for='perfil'>Perfil</label>
        <select id='perfil' name='perfil'>
            <option value='COORDENADOR'>Coordenador</option>
            <option value='PROFESSOR'>Professor</option>
            <option value='ADMIN'>Administrador</option>
            <option value='DIRECCAO'>Direcção</option>
        </select>

        <button class='btn primary' type='submit'>
            Criar conta
        </button>
        </form>
        </section>
        """);

    var lista = service.listarUtilizadores();

    c.append("""
        <section class='panel'>
            <h2>Utilizadores registados</h2>

            <div class='table-wrap'>
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Nome</th>
                            <th>E-mail</th>
                            <th>Perfil</th>
                            <th>Estado</th>
                            <th>Acção</th>
                        </tr>
                    </thead>
                    <tbody>
        """);

    if (lista.isEmpty()) {
        c.append("""
            <tr>
                <td colspan='6'>Não existem utilizadores.</td>
            </tr>
            """);
    } else {
        for (String[] utilizador : lista) {

            c.append("<tr>");

            c.append("<td>").append(esc(utilizador[0])).append("</td>");
            c.append("<td>").append(esc(utilizador[1])).append("</td>");
            c.append("<td>").append(esc(utilizador[2])).append("</td>");
            c.append("<td>").append(esc(utilizador[3])).append("</td>");
            c.append("<td>").append(esc(utilizador[4])).append("</td>");

            c.append("<td>");

            if ("Activo".equals(utilizador[4])
                    && !utilizador[0].equals(String.valueOf(u.id()))) {

                c.append("""
                    <form method='post'
                          action='/utilizadores/desactivar'
                          onsubmit="return confirm('Tem a certeza de que pretende desactivar esta conta?');">

                        <input type='hidden' name='id' value='
                    """);

                c.append(esc(utilizador[0]));

                c.append("""
                    '>

                        <button type='submit' class='btn danger'>
                            Desactivar
                        </button>
                    </form>
                    """);

            } else {
                c.append("<span class='muted'>Sem acção</span>");
            }

            c.append("</td>");
            c.append("</tr>");
        }
    }

    c.append("""
                    </tbody>
                </table>
            </div>
        </section>
        """);

    return page(u, "Utilizadores", c.toString());
}


    private static String field(String label,String name,String placeholder){return "<label for='"+name+"'>"+label+"</label><input id='"+name+"' name='"+name+"' required placeholder='"+esc(placeholder)+"' value='"+(name.equals("data")&&placeholder.matches("\\d{4}-\\d{2}-\\d{2}")?esc(placeholder):"")+"'>";}
    private static class HttpExchangeDummy {}
}
