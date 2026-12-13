# Sprint 5 — Consolidação do MVP, Testes, Documentação e Entrega

- **Período (dias reais):** 10 de Dezembro a 13 de Dezembro de 2026 (entrega até às 23h59)
- **Semanas simuladas:** Semana 9 (10 e 11 de Dezembro) e Semana 10 (12 e 13 de Dezembro)
- **Equipa:** João Nzinga (Product Owner), Joel Cundacami (Scrum Master), Jilson Dimba (Developer)
- **Etiqueta Git (Tag):** `sprint-5`

---

## 1. Planeamento da Sprint (10 de Dezembro de 2026)

### Objectivo da Sprint
Validar integralmente os cinco módulos obrigatórios da Caderneta Digital do Coordenador, concluir os testes e a verificação de interface/acessibilidade, consolidar a documentação em `docs/`, `README.md` e `processo.md`, e publicar a versão final marcada com a etiqueta `sprint-5`.

### Issues Selecionadas
- **#XX** — Validação dos fluxos de negócio em `SistemaService.java` e `Main.java` (autenticação por perfil, turmas/alunos, ocorrências com múltiplos alunos, medidas e histórico individual)
- **#XX** — Refinamento da interface web e responsividade (`src/main/resources/web/style.css` e `Main.java`), incluindo contraste, navegação por teclado e etiquetas nos formulários
- **#XX** — Verificação da persistência (`data/caderneta.db` e `sql/schema.sql`), scripts de arranque (`executar-windows.bat` e `executar-linux-macos.sh`) e registo em `docs/relatorio-testes.md`
- **#XX** — Atualização final da documentação na pasta `docs/` (`arquitectura.md`, `casos-de-uso.md`, `diagrama-casos-de-uso-atualizado.png/.svg` e `requisitos.md`)
- **#XX** — Revisão final do `README.md` (documentação técnica, manual do utilizador e relatório de testes) e atualização do `processo.md`

---

## 2. Reuniões Diárias (Daily Scrum)

### Semana Simulada 9

#### Dia 1 — 10 de Dezembro de 2026
- **João Nzinga (Product Owner):**
  - **O que fiz:** Revisei a lista do produto e priorizei os itens finais de validação funcional e documentação para a Sprint 5.
  - **O que vou fazer:** Testar os cenários de utilização (ocorrência com vários alunos, consulta de histórico individual e indicadores por turma) com dados fictícios.
  - **Impedimentos:** Nenhum.
- **Joel Cundacami (Scrum Master):**
  - **O que fiz:** Encerrei os registos da Sprint 4 e atualizei a iteração da Sprint 5 no quadro Kanban.
  - **O que vou fazer:** Monitorizar o limite de WIP na coluna *Em curso* e acompanhar as revisões de Pull Requests.
  - **Impedimentos:** Nenhum.
- **Jilson Dimba (Developer):**
  - **O que fiz:** Revisei a compilação do projeto (`pom.xml`), as entidades do modelo (`Aluno`, `Turma`, `RegistoCaderneta`, `Utilizador`), `RepositorioBase` e `DatabaseConfig`.
  - **O que vou fazer:** Ajustar detalhes de responsividade e acessibilidade em `src/main/resources/web/style.css` e `Main.java`.
  - **Impedimentos:** Nenhum.

#### Dia 2 — 11 de Dezembro de 2026
- **João Nzinga (Product Owner):**
  - **O que fiz:** Validei o controlo de acesso por perfil e os critérios de aceitação dos cinco módulos mínimos.
  - **O que vou fazer:** Consolidar os documentos `docs/requisitos.md` e `docs/casos-de-uso.md` junto com os diagramas atualizados.
  - **Impedimentos:** Nenhum.
- **Joel Cundacami (Scrum Master):**
  - **O que fiz:** Revi o Pull Request de ajustes de interface e verifiquei o cumprimento das regras de fluxo no quadro.
  - **O que vou fazer:** Redigir e organizar os cenários e resultados em `docs/relatorio-testes.md`.
  - **Impedimentos:** Nenhum.
- **Jilson Dimba (Developer):**
  - **O que fiz:** Concluí os ajustes de layout responsivo e usabilidade/acessibilidade em `style.css` e `Main.java`, verificando `SistemaService.java`.
  - **O que vou fazer:** Atualizar `docs/arquitectura.md` e validar a execução através de `executar-windows.bat` e `executar-linux-macos.sh`.
  - **Impedimentos:** Nenhum.

### Semana Simulada 10

#### Dia 3 — 12 de Dezembro de 2026
- **João Nzinga (Product Owner):**
  - **O que fiz:** Concluí a revisão de `docs/requisitos.md` e `docs/casos-de-uso.md` e validei os dados fictícios (Lei n.º 22/11).
  - **O que vou fazer:** Rever as secções de instalação local, manual do utilizador e relatório de testes no `README.md`.
  - **Impedimentos:** Nenhum.
- **Joel Cundacami (Scrum Master):**
  - **O que fiz:** Finalizei `docs/relatorio-testes.md` e revi o Pull Request da documentação da pasta `docs/`.
  - **O que vou fazer:** Calcular as medidas de fluxo da Sprint 5 e preparar a sessão de Revisão e Retrospectiva.
  - **Impedimentos:** Nenhum.
- **Jilson Dimba (Developer):**
  - **O que fiz:** Testei o arranque limpo da aplicação com `data/caderneta.db` e `sql/schema.sql` e atualizei `docs/arquitectura.md`.
  - **O que vou fazer:** Rever o Pull Request dos testes e apoiar na preparação final da entrega e da defesa.
  - **Impedimentos:** Nenhum.

#### Dia 4 — 13 de Dezembro de 2026
- **João Nzinga (Product Owner):**
  - **O que fiz:** Finalizei a revisão do `README.md` e confirmei o alinhamento do incremento com os pedidos do coordenador de turno.
  - **O que vou fazer:** Conduzir a Revisão da Sprint 5 e apoiar o envio do relatório em PDF até às 23h59.
  - **Impedimentos:** Nenhum.
- **Joel Cundacami (Scrum Master):**
  - **O que fiz:** Atualizei a secção «Desafio a vigiar» no `processo.md` e registei as métricas e eventos da Sprint 5.
  - **O que vou fazer:** Facilitar a Retrospectiva da Sprint 5 e conferir a lista de verificação final do laboratório.
  - **Impedimentos:** Nenhum.
- **Jilson Dimba (Developer):**
  - **O que fiz:** Verifiquei que a aplicação executa localmente sem erros a partir do repositório e que todos os merges estão concluídos na `main`.
  - **O que vou fazer:** Publicar a etiqueta `sprint-5` no último commit da `main` e deixar o ambiente pronto para a defesa.
  - **Impedimentos:** Nenhum.

---

## 3. Revisão da Sprint (13 de Dezembro de 2026)

### O que foi demonstrado
- **Incremento funcional do MVP:** Execução local da aplicação via `Main.java` e `SistemaService.java` com persistência em `data/caderneta.db` (`sql/schema.sql`), cobrindo:
  1. Autenticação por palavra-passe e permissões por perfil.
  2. Gestão de turmas e alunos.
  3. Registo de ocorrências com associação de múltiplos alunos e testemunhas.
  4. Registo e acompanhamento das medidas aplicadas.
  5. Consulta do histórico individual do aluno.
- **Interface e Acessibilidade:** Adaptação a computador e telemóvel (`src/main/resources/web/style.css`), contraste, navegação por teclado, etiquetas em formulários e mensagens de erro claras.
- **Documentação do Repositório:** Pasta `docs/` (`arquitectura.md`, `casos-de-uso.md`, `diagrama-casos-de-uso-atualizado.png/.svg`, `relatorio-testes.md`, `requisitos.md`), `README.md` e `processo.md`.

### Demonstração e Retorno do Coordenador de Turno
- **Forma de demonstração:** Demonstração local da aplicação e partilha das evidências de execução/testes.
- **Retorno recebido:** *(Registar aqui o retorno obtido ou manter o registo formal: "Sem observações pendentes adicionais até ao fecho da sprint; João Nzinga, no papel de Product Owner, representou o coordenador de turno e confirmou o atendimento dos cinco módulos mínimos e dos cenários de utilização.")*

---

## 4. Contribuições e Revisões de Código na Sprint 5

| Membro | Responsabilidade | Contribuição na Sprint 5 (Código, Testes ou Documentação) | Revisão de Código Feita a Colega |
| :--- | :--- | :--- | :--- |
| **João Nzinga** | Product Owner | Revisão de `docs/requisitos.md`, `docs/casos-de-uso.md` e secções do `README.md` (PR #XX) | Revisão do PR #XX (testes e relatório em `docs/relatorio-testes.md`) |
| **Joel Cundacami** | Scrum Master | Redação de `docs/relatorio-testes.md`, registo de `sprints/sprint-5.md` e atualização de `processo.md` (PR #XX) | Revisão do PR #XX (ajustes em `style.css`, `Main.java` e `docs/arquitectura.md`) |
| **Jilson Dimba** | Developer | Ajustes de responsividade/acessibilidade em `style.css` e `Main.java`, `docs/arquitectura.md` e validação de arranque (PR #XX) | Revisão do PR #XX (atualização de `README.md` e documentos de requisitos/casos de uso) |

---

## 5. Medidas de Fluxo (Kanban)

| Medida de Fluxo | Valor na Sprint 5 | Observação |
| :--- | :---: | :--- |
| **Trabalho em Curso (WIP máximo atingido)** | `X` itens | Dentro do limite estabelecido na secção «Regras do quadro» do `processo.md` |
| **Débito (Throughput — itens concluídos)** | `X` itens | Issues concluídas na Sprint 5 |
| **Idade do item mais antigo ainda em curso** | `0` dias | Nenhum item ficou em aberto após o encerramento da sprint |
| **Tempo de ciclo (3 issues concluídas)** | Issue #XX: `X`h / Issue #XX: `X`h / Issue #XX: `X`h | Tempo decorrido desde o início em *Em curso* até *Concluído* |

**Interpretação das medidas:**  
O acompanhamento contínuo do WIP e das revisões de Pull Requests evitou gargalos na reta final e garantiu que os itens de testes e documentação fossem concluídos antes do prazo de 13 de Dezembro às 23h59. Na defesa individual, cada membro apresentará os pontos em que atuou diretamente no código, nos testes e na documentação.

---

## 6. Retrospectiva da Sprint (13 de Dezembro de 2026)

- **O que correu bem:** A separação clara de responsabilidades entre João Nzinga (Product Owner), Joel Cundacami (Scrum Master) e Jilson Dimba (Developer) manteve o ritmo nas Semanas Simuladas 9 e 10 e assegurou revisão cruzada em todos os Pull Requests.
- **O que podia ter corrido melhor:** Antecipar ainda mais os testes de layout responsivo em ecrãs reduzidos e a revisão cruzada do `README.md` teria deixado maior margem para ajustes finais.
- **Ação de melhoria / Atualização em `processo.md` («Desafio a vigiar»):** Manter a verificação obrigatória da execução local limpa e a revisão cruzada em qualquer ajuste pós-sprint antes da defesa, atualizando a secção «Desafio a vigiar» no `processo.md` com o balanço final do processo.
