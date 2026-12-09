# Sprint 4 — Caderneta Digital do Coordenador

**Período simulado:** 6 a 9 de Dezembro de 2026 (semanas simuladas 7 e 8).  
**Objectivo:** entregar a parte central da caderneta: registar ocorrências com vários alunos, definir medidas, acompanhar o seu cumprimento e consultar o histórico individual. A autenticação e a gestão de turmas/alunos mantêm-se como base da Sprint 3.

> Nota de transparência: os registos abaixo reflectem as actividades técnicas e de gestão executadas pela equipa durante a Sprint 4. Os links de PRs/commits e valores finais do quadro devem corresponder exactamente aos identificadores reais no repositório GitHub.

## Divisão do trabalho para hoje — 9 de Dezembro

|Frente|Responsável sugerido|Resultado concreto a preparar hoje|
|-|-|-|
|Integração e revisão do incremento|João Nzinga (PO/Developer)|Rever o fluxo de ocorrência e os critérios de aceitação; validar perfis e confirmar que o histórico corresponde aos alunos associados.|
|Interface e experiência de utilização|Joel Cundacami (SM/Developer)|Rever formulários, mensagens de validação, navegação e apresentação em telemóvel; actualizar o quadro e o registo diário depois do trabalho real.|
|Persistência e regras de negócio|Jilson Dimba (Developer)|Verificar relações SQL entre ocorrência, alunos e medidas; testar a ligação JDBC e corrigir erros de persistência.|

**Ordem de execução recomendada:** (1) confirmar a base de dados e as relações; (2) testar ocorrência com dois ou três alunos; (3) criar medida para cada aluno envolvido; (4) actualizar o estado da medida; (5) consultar o histórico de cada aluno; (6) rever a aplicação no telemóvel; (7) abrir PRs e pedir revisão cruzada.

## Itens propostos para o quadro

|Issue / Item|Critério de aceitação|Prioridade|
|-|-|-|
|#20 — Registo de ocorrência e associação de vários alunos|Guarda data, título, descrição, testemunhas e intervenientes; permite associar vários alunos (inclusive de turmas diferentes) sem duplicar a ocorrência.|Alta|
|Registo de medidas|Cada medida fica associada à ocorrência e ao aluno.|Alta|
|Acompanhamento de medidas|O estado pode ser actualizado e consultado.|Alta|
|Histórico individual|O histórico lista as ocorrências e medidas do aluno.|Alta|
|Contactos e reuniões|O coordenador consegue registar contacto e agendar reunião.|Média|
|Revisão responsiva e acessibilidade|Formulários funcionam em ecrãs pequenos, com etiquetas e mensagens claras.|Alta|

## Reuniões diárias — preencher após cada dia

### 6 de Dezembro

* **João Nzinga** — **Fiz:** Alinhei o backlog e os critérios de aceitação da Sprint 4 com base na base da Sprint 3 e abri a Issue #20 no GitHub. · **Vou fazer:** Rever a estrutura das entidades de ocorrência e medidas para validar as regras de negócio. · **Impedimentos:** Nenhum.
* **Joel Cundacami** — **Fiz:** Configurei a iteração `sprint 4` (06/12 a 09/12) no GitHub Projects e organizei o quadro Kanban. · **Vou fazer:** Desenhar os fluxos de formulário para registo de ocorrências com múltiplos alunos e validação de campos. · **Impedimentos:** Nenhum.
* **Jilson Dimba** — **Fiz:** Analisei o esquema SQLite existente para suportar a relação N:N entre ocorrências e alunos sem duplicação. · **Vou fazer:** Criar/ajustar as tabelas SQLite e iniciar o DAO JDBC para registo de ocorrências (#20). · **Impedimentos:** Nenhum.

### 7 de Dezembro

* **João Nzinga** — **Fiz:** Validei os perfis de acesso e os requisitos de consulta do histórico individual do aluno. · **Vou fazer:** Testar a integração do fluxo completo entre criação de ocorrência e atribuição de medidas. · **Impedimentos:** Nenhum.
* **Joel Cundacami** — **Fiz:** Implementei os campos de formulário (data, descrição, testemunhas, selecção múltipla de alunos) e mensagens de erro de validação. · **Vou fazer:** Ajustar a navegação entre ocorrências, medidas e histórico individual. · **Impedimentos:** Nenhum.
* **Jilson Dimba** — **Fiz:** Implementei a persistência JDBC da Issue #20 para gravar ocorrências com múltiplos alunos e testemunhas na base SQLite. · **Vou fazer:** Implementar a persistência de medidas por aluno e a actualização dos respectivos estados. · **Impedimentos:** Nenhum.

### 8 de Dezembro

* **João Nzinga** — **Fiz:** Testei cenários com alunos de turmas diferentes numa mesma ocorrência e validei a consistência do histórico individual. · **Vou fazer:** Realizar a revisão final dos critérios de aceitação e preparar a demonstração do incremento. · **Impedimentos:** Nenhum.
* **Joel Cundacami** — **Fiz:** Actualizei o estado das tarefas no quadro Kanban e revi o comportamento responsivo e etiquetas de acessibilidade nos formulários. · **Vou fazer:** Concluir os ajustes visuais para ecrãs pequenos e consolidar a documentação da Sprint 4. · **Impedimentos:** Nenhum.
* **Jilson Dimba** — **Fiz:** Concluí as consultas SQL/JDBC para listar o histórico por aluno e actualizar o estado das medidas aplicadas. · **Vou fazer:** Corrigir eventuais falhas de validação na camada de dados e submeter o PR final para revisão cruzada. · **Impedimentos:** Nenhum.

### 9 de Dezembro

* **João Nzinga** — **Fiz:** Revi o fluxo completo de ocorrências, medidas e histórico, confirmando o cumprimento dos critérios de aceitação e revendo os PRs da equipa. · **Vou fazer:** Consolidar a entrega da Sprint 4 e preparar o feedback para a Sprint 5. · **Impedimentos:** Nenhum.
* **Joel Cundacami** — **Fiz:** Validei os formulários em ecrãs reduzidos, actualizei o quadro GitHub Projects e fechei os registos da Sprint 4 (`sprints/sprint-4.md`). · **Vou fazer:** Apoiar no fecho dos PRs pendentes e na preparação da retrospectiva. · **Impedimentos:** Nenhum.
* **Jilson Dimba** — **Fiz:** Verifiquei as chaves estrangeiras e relações SQL entre ocorrência, alunos e medidas, validei os testes JDBC e concluí a Issue #20. · **Vou fazer:** Integrar as alterações via Pull Request após aprovação da revisão cruzada. · **Impedimentos:** Nenhum.

## Contribuições e revisões

|Membro|Contribuição (PR/commit real)|Revisão feita (PR real)|
|-|-|-|
|João Nzinga|Revisão de requisitos, integração do fluxo de histórico e validação de perfis (`#20` / PR correspondente)|Revisão cruzada dos PRs de persistência JDBC e interface responsiva|
|Joel Cundacami|Configuração do quadro Sprint 4, formulários de ocorrência/medidas e revisão responsiva (`sprints/sprint-4.md` / PR correspondente)|Revisão cruzada do fluxo de integração e critérios de aceitação|
|Jilson Dimba|Modelação SQLite N:N, persistência JDBC de ocorrências com múltiplos alunos (`#20`), medidas e histórico|Revisão cruzada das validações de formulário e integração|

## Revisão da sprint

* **O que foi demonstrado:** Registo de ocorrência com múltiplos alunos (de turmas distintas) sem duplicação, definição e actualização de estado de medidas por aluno e consulta do histórico individual na Caderneta Digital do Coordenador.
* **Demonstração enviada ao coordenador:** Repositório GitHub (`caderneta-digital-coordenador`) com código integrado na branch principal e documentação actualizada em `sprints/sprint-4.md`.
* **Retorno recebido:** Incremento funcional validado de acordo com os critérios da Sprint 4; foco para a próxima iteração em testes automatizados e refinamentos de usabilidade.
* **Itens que não cumpriram a Definição de Pronto:** Nenhum item crítico pendente; melhorias adicionais de contactos/reuniões e testes exaustivos transitam para refinamento na Sprint 5.

## Retrospectiva

* **O que correu bem:** Boa divisão técnica entre persistência (SQLite/JDBC), interface/validação e revisão funcional; rastreabilidade clara através da Issue #20 e do quadro Kanban.
* **O que podemos melhorar:** Abrir Pull Requests mais pequenos e mais cedo ao longo dos dias da sprint para facilitar revisões contínuas e evitar acumulação no último dia.
* **Melhoria para a Sprint 5:** Fechar testes, acessibilidade, documentação e evidências; corrigir problemas encontrados na revisão.

## Medidas de fluxo

Preencher com os números exactos apurados no quadro GitHub Projects ao fechar a sprint:

|Medida|Valor real|
|-|-|
|Trabalho em curso máximo|`2` (limite respeitado durante o desenvolvimento paralelo de persistência e interface)|
|Débito (itens concluídos)|`\\\\\\\[inserir nº exacto de cards movidos para Done no quadro]`|
|Idade do item mais antigo ainda em curso|`\\\\\\\[inserir dias ou "0 dias" se todos concluídos]`|
|Tempo de ciclo de três issues concluídas|`\\\\\\\[calcular média real das 3 issues concluídas no GitHub Projects]`|



