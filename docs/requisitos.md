# Requisitos e critérios de aceitação — versão actualizada

## Actores e perfis
- **Administrador:** gere apenas utilizadores, contas e perfis. Não gere turmas, cursos, turnos, alunos ou ocorrências. Quando precisa de informação estatística, solicita o relatório ao Coordenador.
- **Coordenador de turno:** gere turmas e alunos; regista e consulta todas as ocorrências; valida/rejeita ocorrências; regista medidas e acompanha o seu cumprimento; consulta histórico; regista contactos e reuniões; prepara relatórios e indicadores.
- **Professor:** consulta alunos existentes para os associar às ocorrências; regista ocorrências e consulta apenas as que submeteu. Depois da submissão, não pode editar nem eliminar. A validação não permite que outros professores vejam o registo.
- **Direcção:** consulta relatórios e indicadores, sem alterar registos operacionais.

## Requisitos funcionais
- RF01 — O sistema permite autenticação com e-mail e palavra-passe.
- RF02 — O sistema aplica permissões de acordo com o perfil autenticado.
- RF03 — Apenas o Coordenador pode gerir turmas, cursos, classes e turnos.
- RF04 — Apenas o Coordenador pode cadastrar alunos; o Professor pode consultar alunos existentes para os associar a ocorrências.
- RF05 — Uma ocorrência guarda data, título, descrição, testemunhas, intervenientes e o utilizador que a submeteu.
- RF06 — Uma ocorrência pode estar associada a vários alunos, incluindo alunos de turmas diferentes.
- RF07 — O Professor consulta apenas ocorrências cujo autor é o próprio utilizador autenticado, independentemente do estado.
- RF08 — Depois da submissão, o Professor não pode editar nem eliminar a ocorrência.
- RF09 — O Coordenador consulta todas as ocorrências e pode aprovar ou rejeitar as que estão pendentes.
- RF10 — O sistema regista o estado, o Coordenador validador, a data e a decisão/observação da validação.
- RF11 — A aprovação não altera a visibilidade da ocorrência para outros professores.
- RF12 — Só podem ser registadas medidas em ocorrências aprovadas; cada medida fica associada à ocorrência e a um aluno nela envolvido.
- RF13 — O Coordenador pode acompanhar medidas nos estados PENDENTE, EM CURSO, CUMPRIDA e NÃO CUMPRIDA.
- RF14 — O Coordenador pode consultar o histórico de ocorrências de cada aluno.
- RF15 — O Coordenador pode registar contactos com encarregados e agendar reuniões.
- RF16 — O Coordenador prepara relatórios e indicadores; a Direcção pode consultá-los.
- RF17 — O Administrador gere utilizadores e perfis, sem acesso operacional a ocorrências, alunos, turmas ou relatórios.

## Requisitos não funcionais
- RNF01 — Interface responsiva para computador e telemóvel.
- RNF02 — Formulários com etiquetas claras, mensagens de erro compreensíveis e navegação por teclado.
- RNF03 — Palavras-passe não são guardadas em texto simples.
- RNF04 — As operações de leitura e escrita são limitadas pelo perfil do utilizador.
- RNF05 — Os dados persistem numa base de dados relacional SQLite.
- RNF06 — Os dados usados na demonstração são fictícios.

## Histórias de utilizador e critérios de aceitação

### HU01 — Professor submete ocorrência
Como professor, quero registar uma ocorrência associando um ou mais alunos existentes, para comunicar um acontecimento ao Coordenador.
- Dado que existem alunos registados, quando selecciono um ou mais e submeto a ocorrência, então o sistema guarda o meu identificador como autor e coloca o registo em PENDENTE.
- Depois de submeter, não existem operações de edição ou eliminação disponíveis ao Professor.
- O Professor continua a consultar a ocorrência mesmo depois de aprovada ou rejeitada; os outros professores não a conseguem consultar.

### HU02 — Coordenador valida ocorrência
Como Coordenador, quero consultar todas as ocorrências pendentes e aprovar ou rejeitar cada uma.
- O sistema mostra o nome do Professor que submeteu cada ocorrência.
- Ao validar, guarda o estado final, o identificador do Coordenador, a data e a observação da decisão.

### HU03 — Coordenador regista e acompanha medida
Como Coordenador, quero associar uma medida a um aluno de uma ocorrência aprovada, para acompanhar a decisão tomada.
- A medida exige ocorrência aprovada, aluno associado e descrição.
- Os estados permitidos são PENDENTE, EM CURSO, CUMPRIDA e NÃO CUMPRIDA.

### HU04 — Consultar histórico individual
Como Coordenador, quero consultar as ocorrências associadas a um aluno, para perceber o seu percurso e apoiar decisões.
- Ao seleccionar um aluno, o sistema lista as ocorrências associadas, da mais recente para a mais antiga.

### HU05 — Direcção consulta indicadores
Como membro da Direcção, quero consultar relatórios e indicadores, para acompanhar a situação escolar.
- O painel apresenta totais de ocorrências por estado, medidas por cumprir/cumpridas e ocorrências por turma.
- A Direcção tem acesso de consulta, sem alterar os registos.

## Decisões de âmbito
Os módulos mínimos do enunciado continuam a orientar a prioridade. Relatórios e indicadores foram acrescentados ao incremento para consulta da Direcção. Contactos e reuniões permanecem como funcionalidades complementares. O Administrador não gere a estrutura escolar nem consulta directamente os relatórios; solicita-os ao Coordenador.
