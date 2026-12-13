-- Caderneta Digital do Coordenador de Turno
-- SQLite. Todos os dados de demonstração devem ser fictícios.
PRAGMA foreign_keys = ON;
CREATE TABLE IF NOT EXISTS utilizadores (id INTEGER PRIMARY KEY AUTOINCREMENT, nome TEXT NOT NULL, email TEXT UNIQUE NOT NULL, senha_hash TEXT NOT NULL, perfil TEXT NOT NULL CHECK(perfil IN ('ADMIN','COORDENADOR','PROFESSOR','DIRECCAO')), activo INTEGER NOT NULL DEFAULT 1);
CREATE TABLE IF NOT EXISTS turmas (id INTEGER PRIMARY KEY AUTOINCREMENT, nome TEXT NOT NULL UNIQUE, curso TEXT NOT NULL, classe TEXT NOT NULL, turno TEXT NOT NULL);
CREATE TABLE IF NOT EXISTS alunos (id INTEGER PRIMARY KEY AUTOINCREMENT, numero TEXT UNIQUE NOT NULL, nome TEXT NOT NULL, turma_id INTEGER NOT NULL REFERENCES turmas(id), encarregado TEXT, telefone TEXT, activo INTEGER NOT NULL DEFAULT 1);
CREATE TABLE IF NOT EXISTS ocorrencias (id INTEGER PRIMARY KEY AUTOINCREMENT, data TEXT NOT NULL, titulo TEXT NOT NULL, descricao TEXT NOT NULL, testemunhas TEXT, intervenientes TEXT, estado TEXT NOT NULL DEFAULT 'PENDENTE', criado_por INTEGER REFERENCES utilizadores(id), validado_por INTEGER REFERENCES utilizadores(id), validado_em TEXT, decisao TEXT);
CREATE TABLE IF NOT EXISTS ocorrencia_alunos (ocorrencia_id INTEGER NOT NULL REFERENCES ocorrencias(id) ON DELETE CASCADE, aluno_id INTEGER NOT NULL REFERENCES alunos(id), PRIMARY KEY(ocorrencia_id,aluno_id));
CREATE TABLE IF NOT EXISTS medidas (id INTEGER PRIMARY KEY AUTOINCREMENT, ocorrencia_id INTEGER NOT NULL REFERENCES ocorrencias(id) ON DELETE CASCADE, aluno_id INTEGER NOT NULL REFERENCES alunos(id), descricao TEXT NOT NULL, prazo TEXT, estado TEXT NOT NULL DEFAULT 'PENDENTE', observacao TEXT);
CREATE TABLE IF NOT EXISTS contactos (id INTEGER PRIMARY KEY AUTOINCREMENT, aluno_id INTEGER NOT NULL REFERENCES alunos(id), data TEXT NOT NULL, canal TEXT NOT NULL, descricao TEXT NOT NULL, resultado TEXT);
CREATE TABLE IF NOT EXISTS reunioes (id INTEGER PRIMARY KEY AUTOINCREMENT, aluno_id INTEGER REFERENCES alunos(id), data TEXT NOT NULL, assunto TEXT NOT NULL, estado TEXT NOT NULL DEFAULT 'AGENDADA');
CREATE INDEX IF NOT EXISTS idx_ocorrencias_data ON ocorrencias(data);
CREATE INDEX IF NOT EXISTS idx_medidas_estado ON medidas(estado);
