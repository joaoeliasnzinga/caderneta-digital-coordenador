\# Sprint 3



Período: semanas simuladas 5 e 6 (2 a 5 de Dezembro de 2026, conforme o enunciado).

Equipa: João Nzinga (Product Owner e Developer), Joel Cundacami (Scrum Master e Developer), Jilson Dimba (Developer).



\## Ferramentas utilizadas



| Ferramenta | Para quê | Evidência de uso |

|---|---|---|

| Git e GitHub | Código, ramos, pull requests e revisões | Histórico e pull requests |

| GitHub Projects | Quadro Kanban e sprints | Quadro público |

| Java (JDK e JDBC) | Aplicação e lógica do sistema | Repositório |

| SQLite (local); PostgreSQL se publicarmos | Guardar os dados | Modelo de dados |

| WhatsApp | Dúvidas e demonstrações ao coordenador | Capturas de ecrã |

| Google Gemini | Apoio a explicações e código | Declaração no relatório |



\## Planeamento



\*\*Objectivo da Sprint.\*\* Construir o esqueleto funcional da aplicação em Java e a base de dados inicial, e implementar os primeiros módulos base (autenticação/perfis e gestão de turmas e alunos) para suportar a caderneta.



| Issue | Responsável | Revisor |

|---|---|---|

| #9 Esqueleto da aplicação em Java e esquema da base de dados | Jilson Dimba | João Nzinga |

| #12 Gestão de utilizadores e perfis de acesso | João Nzinga | Joel Cundacami |

| #13 Cadastro e listagem de turmas e alunos | Joel Cundacami | Jilson Dimba |

| #14 Registo diário e acompanhamento da Sprint 3 | Joel Cundacami | João Nzinga |



\## Reuniões diárias



\### 2 de Dezembro

\- João Nzinga — Fiz: fecho da análise da Sprint 2 e priorização do backlog para o arranque do produto mínimo · Vou fazer: associar as issues à iteração Sprint 3 no quadro e preparar a estrutura de utilizadores/perfis (#12) · Impedimentos: nenhum

\- Joel Cundacami — Fiz: encerramento do registo da Sprint 2 (`sprints/sprint-2.md`) e verificação do quadro Kanban · Vou fazer: abrir o ficheiro `sprints/sprint-3.md` e iniciar a estrutura de turmas e alunos (#13) · Impedimentos: nenhum

\- Jilson Dimba — Fiz: conclusão dos diagramas de casos de uso e modelo de dados inicial da Sprint 2 · Vou fazer: criar o ramo da issue #9 e montar o esqueleto do projeto em Java com o script da base de dados · Impedimentos: definição final da stack em Java e SQLite/PostgreSQL



\### 3 de Dezembro

\- João Nzinga — Fiz: associação das issues ao campo Iteration (Sprint 3) e início da implementação dos perfis de acesso (#12) · Vou fazer: concluir o CRUD de utilizadores e rever o PR da issue #9 · Impedimentos: nenhum

\- Joel Cundacami — Fiz: criação e publicação do ficheiro `sprints/sprint-3.md` com o planeamento e registos iniciais · Vou fazer: avançar com o cadastro e listagem de turmas e alunos (#13) e atualizar o registo diário · Impedimentos: aguardar a integração do esqueleto base (#9) na `main` para encaixar os repositórios

\- Jilson Dimba — Fiz: estruturação das pastas do projeto Java (`model`, `config`, `repository`, `service`, `ui`) e criação do `schema.sql` (#9) · Vou fazer: finalizar os testes de ligação JDBC, abrir o PR #9 para revisão e apoiar a revisão da issue #13 · Impedimentos: nenhum



\### 4 de Dezembro

\- João Nzinga — Fiz: conclusão da gestão de utilizadores e perfis (#12) com submissão de PR e revisão do PR #9 · Vou fazer: validar a integração das primeiras funcionalidades na `main` e preparar os cenários de demonstração · Impedimentos: nenhum

\- Joel Cundacami — Fiz: conclusão do cadastro e listagem de turmas e alunos (#13) com submissão de PR e atualização do diário · Vou fazer: rever o PR #12 e preparar o ambiente de execução para a revisão da sprint · Impedimentos: nenhum

\- Jilson Dimba — Fiz: integração do esqueleto Java e base de dados (#9) após revisão e revisão de código do PR #13 · Vou fazer: corrigir eventuais ajustes de integração entre os módulos e preparar a demonstração funcional · Impedimentos: nenhum



\### 5 de Dezembro

\- João Nzinga — Fiz: validação funcional dos módulos integrados e envio da demonstração ao coordenador de turno · Vou fazer: registar o retorno recebido e apoiar o fecho da Sprint 3 · Impedimentos: nenhum

\- Joel Cundacami — Fiz: atualização final do `sprints/sprint-3.md` com contribuições, retrospectiva e medidas de fluxo · Vou fazer: criar a etiqueta `sprint-3` após o merge final e organizar as evidências da sprint · Impedimentos: nenhum

\- Jilson Dimba — Fiz: verificação final da compilação e ligação à base de dados na `main` · Vou fazer: preparar o arranque do módulo de criação e registo da caderneta para a Sprint 4 · Impedimentos: nenhum



\## Contribuições e revisões



| Membro | Contribuição relevante | Revisão feita a um colega |

|---|---|---|

| João Nzinga | PR #12 — Gestão de utilizadores e perfis | Revisão no PR #9 — Esqueleto Java e BD |

| Joel Cundacami | PR #13 — Cadastro de turmas e alunos; PR #14 — Registo `sprints/sprint-3.md` | Revisão no PR #12 — Utilizadores e perfis |

| Jilson Dimba | PR #9 — Esqueleto Java e esquema da BD | Revisão no PR #13 — Turmas e alunos |



\## Revisão da sprint



\- O que foi demonstrado: esqueleto funcional da aplicação em Java ligado à base de dados (SQLite/PostgreSQL), gestão inicial de utilizadores/perfis e cadastro/listagem de turmas e alunos a executar sem erros.

\- Demonstração enviada ao coordenador: vídeo curto (1–2 minutos) e capturas de ecrã do sistema em execução enviados no grupo de WhatsApp ou apresentados na aula.

\- Retorno recebido: aprovação da estrutura base implementada; o coordenador (ou o Product Owner em representação na ausência de retorno directo) validou o avanço para a funcionalidade central de criação e registo da caderneta na Sprint 4.



\## Retrospectiva



\- O que correu bem: o limite de itens em curso evitou bloqueios, as issues avançaram dentro do prazo e todas as alterações passaram por revisão cruzada antes do merge.

\- O que podemos melhorar: integrar o esqueleto base logo nas primeiras horas da sprint para desbloquear ainda mais cedo os módulos dependentes.

\- Melhoria para a Sprint 4: priorizar logo no primeiro dia o módulo de criação e registo de ocorrências na caderneta e manter a atualização diária dos cartões e PRs.



\## Medidas de fluxo (valores em 5/12/2026)



| Medida | Valor |

|---|---|

| Trabalho em curso (máximo atingido) | 3 itens em curso em simultâneo (#9, #12 e #13) |

| Débito (itens concluídos na sprint) | 4 (#9, #12, #13 e #14) |

| Idade do item mais antigo ainda em curso | 0 dias (todos os itens planeados para a Sprint 3 concluídos) |

| Tempo de ciclo de três issues concluídas | Issue #9: \~2 dias (2/12 a 4/12); Issue #12: \~2 dias (3/12 a 5/12); Issue #13: \~2 dias (3/12 a 5/12) |



Interpretação: ao respeitar o limite máximo de itens em curso definido na retrospectiva anterior, a equipa concluiu todas as tarefas planeadas dentro da sprint, mantendo tempo de ciclo de cerca de 2 dias por issue e fluxo contínuo de revisões.



\## Etiqueta



`sprint-3`

