# Processo do grupo — Caderneta Digital do Coordenador de Turno

Engenharia de Software I · ISPTEC · 2026/2027 · Turma M3
Membros: João Nzinga, Joel Cundacami, Jilson Dimba

> Este ficheiro é o acordo de trabalho do grupo e é revisto em cada retrospectiva.

## Equipa

| Membro | Responsabilidade | Tarefas no projecto |
|---|---|---|
| João Nzinga | Product Owner (e Developer) | Mantém e ordena a lista do produto; escreve as histórias e os critérios de aceitação; fala com o coordenador de turno e, se não houver retorno, representa-o; aceita os itens concluídos |
| Joel Cundacami | Scrum Master (e Developer) | Garante que os eventos acontecem e ficam registados no próprio dia; cuida do quadro e do processo.md; calcula as medidas de fluxo; remove impedimentos |
| Jilson Dimba | Developer | Constrói o incremento (código, testes e documentação técnica); mantém o README de instalação e execução |

Num grupo de três, todos são também Developers e todos programam, testam e revêem código.

**Responsabilidades e não papéis.** O Scrum Guide 2020 fala em responsabilidades (*accountabilities*) porque descreve aquilo por que alguém responde e não um cargo. Assim, o Product Owner responde pelo valor do produto e da lista do produto, o Scrum Master pela eficácia da equipa e do uso do Scrum, e os Developers pela qualidade do incremento. Uma pessoa pode ter mais do que uma responsabilidade, como acontece no nosso grupo, e a Scrum Team é uma unidade única, sem hierarquias nem subequipas.

## Valores do grupo

| Valor do Manifesto Ágil | Decisão do grupo na Caderneta | O que continua a ter valor (lado direito) |
|---|---|---|
| Indivíduos e interacções mais do que processos e ferramentas | Combinar uma conversa curta por dia e resolver dúvidas por chamada ou WhatsApp antes de abrir longas discussões escritas | Processos e ferramentas: mantemos o processo.md, o quadro e o Git |
| Software funcional mais do que documentação abrangente | Mostrar ao coordenador de turno uma versão a funcionar no fim de cada sprint | Documentação: mantemos requisitos, README e relatório de testes, mas curtos |
| Colaboração com o cliente mais do que negociação de contratos | Enviar dúvidas e demonstrações ao coordenador no WhatsApp, com captura de ecrã | Contratos: a lista de requisitos continua a ser a referência escrita |
| Responder à mudança mais do que seguir um plano | Reordenar a lista do produto em cada planeamento conforme o retorno recebido | Plano: mantemos as 5 sprints e o Objectivo do Produto |

**«Mais do que» não significa «em vez de».** O Manifesto afirma que, embora exista valor nos itens da direita, os da esquerda valem mais. Por exemplo, não abandonamos a documentação: escrevemos o suficiente (requisitos, README) para que a equipa e o coordenador se entendam, mas só consideramos o trabalho avançado quando há software a funcionar.

## Eventos

| Evento | Propósito | Quem participa | Máximo no Guia (sprint de 1 mês) | Duração do grupo | O que sai |
|---|---|---|---|---|---|
| Sprint | Ciclo fixo em que se cria um incremento utilizável | Scrum Team | 1 mês ou menos | 4 dias (2 semanas simuladas) | Incremento |
| Planeamento da sprint | Definir porquê, o quê e como | Scrum Team | 8 h | 30 min | Objectivo da Sprint e lista da sprint |
| Reunião diária | Inspeccionar o progresso rumo ao Objectivo da Sprint | Developers | 15 min | Escrita no ficheiro da sprint, cerca de 5 min por membro | Entradas diárias e plano do dia seguinte |
| Revisão da sprint | Inspeccionar o resultado e adaptar a lista do produto | Scrum Team e coordenador de turno | 4 h | 20 min | Lista do produto ajustada e retorno do coordenador |
| Retrospectiva | Planear melhorias na qualidade e na eficácia | Scrum Team | 3 h | 15 min, na mesma sessão da revisão | Melhorias para a sprint seguinte |

**Justificação.** O Guia indica máximos e refere que, em sprints mais curtas, os eventos costumam ser mais curtos. A nossa sprint tem 4 dias e as aulas são limitadas, por isso reduzimos as durações. A reunião diária é escrita para ficar registada no GitHub, e a revisão e a retrospectiva fazem-se na mesma sessão, mas com registos separados para cada uma cumprir o seu propósito.

## Objectivo do Produto e Definição de Pronto

**Objectivo do Produto.** Permitir que o coordenador de turno de uma instituição de ensino médio técnico registe ocorrências, aplique e acompanhe medidas e consulte o histórico de cada aluno num único sítio, no computador ou no telemóvel, em vez de dispersar a informação por cadernos e folhas de cálculo.

**Objectivo da Sprint 1.** Deixar o projecto pronto para ser construído: processo acordado, lista do produto com histórias e critérios de aceitação, quadro Kanban configurado e esqueleto da aplicação a correr localmente.

**Definição de Pronto.** Um item só está pronto quando:
1. cumpre todos os critérios de aceitação da issue;
2. o código está num pull request revisto e aprovado por outro membro;
3. está integrado na `main` e a aplicação executa localmente sem erros;
4. foi testado no computador e no telemóvel e cumpre os pontos de acessibilidade pedidos;
5. usa apenas dados fictícios;
6. a documentação afectada (README, requisitos) está actualizada;
7. a issue foi fechada com «Closes #n» e movida para «Concluído».

**Compromissos.** Cada artefacto tem um compromisso que lhe dá foco: a Lista do Produto tem o Objectivo do Produto, a lista da sprint tem o Objectivo da Sprint e o Incremento tem a Definição de Pronto. Um item que no fim da sprint não cumpre a Definição de Pronto não é integrado nem apresentado na revisão e regressa à lista do produto para ser reavaliado.

## Regras do quadro

**Práticas do Kanban** (Kanban Guide): definir e visualizar o fluxo, gerir activamente os itens em curso e melhorar o fluxo. No nosso quadro:
- *Visualizar o fluxo:* as colunas abaixo.
- *Gerir activamente:* limite de trabalho em curso e atenção à idade dos itens, discutidos na reunião diária.
- *Melhorar o fluxo:* as medidas são analisadas na retrospectiva.

| Coluna | Significado | Limite |
|---|---|---|
| Lista do produto | Item ainda não escolhido para a sprint | — |
| A fazer | Escolhido para a sprint, ninguém o começou | — |
| Em curso | Alguém trabalha nele num ramo | 3 |
| Em revisão | Pull request aberto, à espera de revisão por outro membro | 2 |
| Concluído | Cumpre a Definição de Pronto | — |

**Justificação do limite.** Somos três, por isso no máximo três itens em curso, um por pessoa, para terminar antes de começar mais. Limitamos a revisão a dois para que ninguém deixe pull requests parados.

## Desafio a vigiar

Preencher depois de ler o resumo, a discussão e as conclusões de Ahmad, Markkula e Oivo (2013): dois benefícios, dois desafios e a escolha de um desafio.

**Desafio escolhido pelo grupo:** [indicar, citando o artigo]
**O que vamos fazer para o reduzir:** [indicar]
**Revisões:** Sprint 1 [ ] · Sprint 2 [ ] · Sprint 3 [ ] · Sprint 4 [ ] · Sprint 5 [ ]

## Como combinamos o Scrum e o Kanban

| Aspecto | Scrum | Kanban |
|---|---|---|
| Ritmo das entregas | Sprints de duração fixa, com incremento no fim | Fluxo contínuo, sem ciclos fixos |
| Responsabilidades | Product Owner, Scrum Master e Developers | Não prescreve responsabilidades |
| Mudanças a meio do ciclo | O Objectivo da Sprint não muda; o trabalho pode ser renegociado com o Product Owner | Itens podem entrar a qualquer momento, respeitando o limite de trabalho em curso |
| Medidas | Sem medidas obrigatórias; usa Objectivos e Definição de Pronto | Trabalho em curso, débito, tempo de ciclo e idade do item |

**A nossa combinação.** Do Scrum usamos as sprints, as três responsabilidades, os cinco eventos e os três artefactos. Do Kanban usamos o quadro, as colunas, o limite de trabalho em curso e as quatro medidas de fluxo. As medidas apoiam os eventos: na reunião diária olhamos para a idade dos itens em curso e para os bloqueios; na retrospectiva analisamos o débito e o tempo de ciclo para decidir o que mudar.

## Ferramentas

| Ferramenta | Para quê | Evidência de uso |
|---|---|---|
| Git e GitHub | Código, ramos, pull requests e revisões | Histórico e pull requests |
| GitHub Projects | Quadro Kanban e sprints | Quadro público |
| Java (JDK, JDBC e Maven/IDE) | Estrutura do projeto | lógica de negócio e acesso a dadosRepositório e código fonte |
| PostgreSQL | Guardar os dados (tabelas, relações e registos) | Script SQL e modelo de dados |
| WhatsApp | Dúvidas e demonstrações ao professor | Capturas de ecrã |
| [Ferramenta de IA usada] | Google Gemini(Apoio a explicações e código)| Revisão no relatório |

## Regras de uso da IA

1. Verificamos nas fontes oficiais tudo o que a IA disser.
2. Registamos no relatório a ferramenta, a finalidade e a parte do trabalho.
3. Cada membro tem de conseguir explicar sozinho qualquer parte do código e do relatório.
4. O código gerado por IA só entra através de pull request revisto por um colega, que o testa.
5. Issues, ramos, revisões e registos das sprints são feitos por nós.

### Actividade 8 — Verificação da IA (a preencher)

- Ferramenta e data: [ ]
- Pergunta: «Quais são os papéis do Scrum e os seus eventos?»
- Resposta obtida: [colar]
- Análise face ao Scrum Guide 2020: [indicar pelo menos uma diferença, omissão ou termo desactualizado e a secção do Guia]. Pontos a confrontar: se fala em «Development Team» em vez de «Developers», em «papéis» em vez de «responsabilidades», se refere as três perguntas da reunião diária como obrigatórias, e se menciona o Objectivo do Produto e os compromissos.
