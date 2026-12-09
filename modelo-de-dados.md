# Modelo de dados

Base de dados SQLite. O ficheiro `sql/schema.sql` cria todas as tabelas e é a fonte deste documento.

``
    UTILIZADORES ||--o{ OCORRENCIAS : regista
    TURMAS ||--o{ ALUNOS : contem
    OCORRENCIAS ||--o{ OCORRENCIA_ALUNOS : envolve
    ALUNOS ||--o{ OCORRENCIA_ALUNOS : participa
    OCORRENCIAS ||--o{ MEDIDAS : origina
    ALUNOS ||--o{ MEDIDAS : recebe
    ALUNOS ||--o{ CONTACTOS : tem
    ALUNOS ||--o{ REUNIOES : tem
``

| Tabela | Para quê | Requisitos |
|---|---|---|
| utilizadores | Contas e perfil (ADMIN, COORDENADOR, DIRECCAO); a palavra-passe guarda-se só como hash | RF01, RF02 |
| turmas | Turma com curso, classe e turno | RF03 |
| alunos | Identificação do aluno, turma e encarregado | RF04, RF05 |
| ocorrencias | Data, local, título, descrição, testemunhas, intervenientes, estado e quem registou | RF06, RF08 |
| ocorrencia_alunos | Liga vários alunos à mesma ocorrência | RF07 |
| medidas | Medida aplicada a um aluno de uma ocorrência, com prazo e estado (pendente, em cumprimento, cumprida) | RF09, RF10 |
| contactos | Contactos feitos com o encarregado | RF11 |
| reunioes | Reuniões agendadas | RF12 |

O histórico do aluno (RF14) não tem tabela própria: obtém-se juntando `ocorrencia_alunos`, `ocorrencias` e `medidas` pelo `aluno_id`.

## Decisões de simplificação

- Turno, curso e classe são texto dentro de `turmas`, e o encarregado é texto dentro de `alunos`. Se houver tempo, passam a tabelas próprias.
- Testemunhas e intervenientes são texto dentro de `ocorrencias`.
- Datas guardadas como texto ISO 8601, porque o SQLite não tem tipo de data.
- O utilizador administrador inicial é criado pelo código Java, para a palavra-passe ser guardada com hash.
- Correspondência com as classes Java: `Utilizador`, `Turma`, `Aluno`, `Ocorrencia` (renomear `RegistoCaderneta`) e `Medida`.
