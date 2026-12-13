# Processo de trabalho — Caderneta Digital do Coordenador

## 1. Forma de trabalho

A equipa organiza o desenvolvimento em sprints curtas, usando Scrum para planear, acompanhar e rever o trabalho. O quadro Kanban do GitHub Projects torna visível o que está por fazer, o que está em curso e o que já foi concluído. O Git e os pedidos de integração permitem acompanhar as alterações e pedir revisão antes de integrar código.

## 2. Equipa e responsabilidades

| Membro | Papel principal | Responsabilidade no projecto |
|---|---|---|
| João Nzinga | Product Owner | Ajudar a ordenar o backlog, esclarecer o valor das funcionalidades e validar o incremento. |
| Joel Cundacami | Scrum Master | Apoiar a organização da sprint, acompanhar impedimentos e manter os registos do processo. |
| Jilson Dimba | Developer | Participar na implementação, modelação de dados, testes e integração. |

Os papéis não impedem que os membros contribuam em conjunto para análise, programação, testes e documentação. As contribuições e revisões de cada sprint devem ser comprovadas pelo histórico real do GitHub.

## 3. Fluxo Kanban

O grupo deve manter as issues organizadas em estados equivalentes a **Lista do produto**, **A fazer**, **Em curso**, **Em revisão** e **Concluído**. O trabalho em curso deve ser limitado para evitar que muitas tarefas fiquem abertas ao mesmo tempo. Cada issue deve ter critérios de aceitação e uma sprint atribuída no campo Iteration.

## 4. Eventos da sprint

- **Planeamento:** definir o objectivo da sprint e seleccionar as issues que a equipa consegue concluir.
- **Reunião diária:** cada membro regista o que fez, o que pretende fazer e os impedimentos.
- **Revisão:** demonstrar o incremento funcional e registar o retorno recebido.
- **Retrospectiva:** identificar o que correu bem, o que deve melhorar e uma acção concreta para a sprint seguinte.

Como o laboratório usa semanas simuladas, os eventos podem ser curtos, mas os registos devem corresponder ao trabalho real e ser publicados no próprio dia sempre que possível.

## 5. Definição de Pronto

Uma issue só deve ser considerada concluída quando:
1. cumpre os critérios de aceitação;
2. o código compila e a funcionalidade foi testada;
3. a alteração foi submetida num ramo e num pedido de integração;
4. outro membro fez a revisão antes da integração;
5. a documentação afectada foi actualizada;
6. a issue e o quadro foram actualizados com o estado correcto.

## 6. Ferramentas

| Ferramenta | Utilização |
|---|---|
| Git e GitHub | Versionamento, ramos, pedidos de integração e revisões. |
| GitHub Projects | Backlog, quadro Kanban, iterações e acompanhamento do fluxo. |
| Java 17 | Implementação da lógica da aplicação e servidor local. |
| JDBC e SQLite | Persistência relacional dos dados. |
| Maven | Gestão da compilação e dependências. |
| Navegador web | Utilização e validação da interface responsiva. |
| Ferramenta de IA | Apoio a explicações, revisão e preparação de código/documentação; o grupo deve declarar a ferramenta realmente usada e confirmar todo o conteúdo. |

As ferramentas adicionais só devem ser apresentadas como utilizadas por todos quando houver evidência de utilização por todos os membros.

## 7. Comunicação e transparência

As dúvidas sobre os pedidos do coordenador devem ser contextualizadas e colocadas no canal combinado pela equipa ou na aula. Não se devem registar contribuições, revisões, respostas do coordenador ou datas que não tenham acontecido. Quando não houver retorno, o registo deve dizê-lo claramente.

## 8. Desafio a vigiar

Manter o trabalho em curso controlado e não deixar a revisão para o último dia. O grupo deve verificar diariamente o quadro, actualizar o ficheiro da sprint e pedir revisão cruzada antes de integrar alterações.
