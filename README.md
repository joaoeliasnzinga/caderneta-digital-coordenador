# Caderneta Digital do Coordenador de Turno

Aplicação académica para organizar turmas, alunos, ocorrências escolares, medidas e histórico individual. O projecto foi preparado para correr localmente, com Java no servidor, SQLite para guardar os dados e uma interface web que se adapta ao computador e ao telemóvel.

> Os nomes, matrículas e contactos que aparecem na primeira execução são fictícios e servem apenas para demonstração. Antes de usar a aplicação com dados reais, altere as palavras-passe de demonstração e reveja as regras de segurança com a instituição.

## 1. Documentação técnica — instalar e executar

### Requisitos
- JDK 17 ou superior;
- Maven 3.8 ou superior;
- ligação à Internet na primeira compilação, para o Maven descarregar o driver SQLite.

### Passos
1. Extraia o ZIP.
2. Abra o Apache NetBeans e escolha **File → Open Project**.
3. Seleccione a pasta `caderneta-digital-coordenador` (a que contém o `pom.xml`).
4. Aguarde o NetBeans reconhecer o projecto Maven e descarregar a dependência SQLite.
5. Abra `src/main/java/com/grupo/caderneta/Main.java` e execute **Run Project**. Se o NetBeans pedir a classe principal, indique `com.grupo.caderneta.Main`.
6. Abra `http://localhost:8080` no navegador.

Também pode executar pelo terminal integrado do NetBeans com `mvn clean package` e depois `mvn exec:java -Dexec.mainClass="com.grupo.caderneta.Main"`.

No Windows, também pode executar `executar-windows.bat`; em Linux/macOS, use `./executar-linux-macos.sh`. A base de dados é criada automaticamente em `data/caderneta.db`. A pasta `data` não deve ser apagada se quiser manter os registos. Para começar uma demonstração limpa, feche a aplicação e apague apenas esse ficheiro; na próxima execução as tabelas e os dados fictícios serão criados novamente.

Também pode iniciar com `java -cp "target/classes;CAMINHO_DO_SQLITE_JAR" com.grupo.caderneta.Main` no Windows, ou substituir `;` por `:` em Linux/macOS. A forma recomendada é usar Maven.

### Contas de demonstração

| Perfil | E-mail | Palavra-passe |
|---|---|---|
| Administrador | admin@caderneta.local | admin123 |
| Coordenador | coordenador@caderneta.local | coord123 |
| Professor | professor@caderneta.local | prof123 |
| Direcção | direccao@caderneta.local | direc123 |

As palavras-passe são guardadas com derivação PBKDF2 e salt individual. As contas são criadas apenas quando a base de dados está vazia. Mude as credenciais antes de qualquer utilização fora da demonstração local.

### Organização do código

- `config/DatabaseConfig.java`: ligação SQLite e activação das chaves estrangeiras.
- `model/`: estruturas de dados do domínio (utilizador, turma, aluno e registo de caderneta).
- `repository/`: pasta reservada à separação dos acessos SQL à medida que as próximas tarefas forem integradas; nesta versão, as operações JDBC estão centralizadas no serviço para facilitar a leitura do incremento.
- `service/SistemaService.java`: regras de negócio, autenticação e operações JDBC.
- `Main.java`: arranque do servidor HTTP e encaminhamento dos pedidos.
- `src/main/resources/web/style.css`: interface responsiva.
- `sql/schema.sql`: definição das tabelas e índices.

## 2. Manual do utilizador

1. Entre com uma das contas da tabela acima.
2. Em **Turmas**, crie as turmas que pretende utilizar.
3. Em **Alunos**, registe os alunos e associe cada um a uma turma.
4. Em **Ocorrências**, descreva o acontecimento e seleccione um ou mais alunos. A selecção múltipla permite registar um único episódio que envolveu alunos de turmas diferentes. No primeiro arranque existem três alunos fictícios, distribuídos por duas turmas, para testar este cenário. Preencha também testemunhas e intervenientes.
5. Em **Medidas**, associe uma decisão à ocorrência e a um dos alunos que participou nela, indique o prazo e actualize o estado quando houver acompanhamento. A aplicação valida esta associação antes de guardar.
6. Em **Histórico**, escolha um aluno para consultar as ocorrências em que esteve envolvido e as medidas registadas para esse aluno em cada ocorrência.
7. Em **Contactos** e **Reuniões**, registe o contacto com o encarregado ou agende uma reunião de acompanhamento.
8. Termine a sessão através do ícone no rodapé do menu lateral.

### Perfis e permissões
- **ADMIN**: gere apenas utilizadores, contas e perfis. Não gere turmas, cursos, turnos, alunos nem ocorrências. Para obter informação estatística, solicita o relatório ao Coordenador.
- **COORDENADOR**: gere turmas e alunos; regista e consulta todas as ocorrências; valida ou rejeita ocorrências; regista medidas; acompanha medidas; consulta históricos; regista contactos e reuniões; prepara relatórios e indicadores.
- **PROFESSOR**: consulta alunos existentes para os associar a ocorrências; regista ocorrências e consulta apenas as que submeteu. Depois da submissão, não pode editar nem eliminar a ocorrência. Continua a vê-la depois da validação, mas os outros professores não a conseguem consultar.
- **DIRECCAO**: consulta os relatórios e indicadores preparados pelo Coordenador, sem alterar os registos.

### Validação de ocorrências
Uma ocorrência é criada no estado **PENDENTE**. O Coordenador pode aprová-la ou rejeitá-la, registando a sua decisão e a data da validação. Só as ocorrências aprovadas ficam disponíveis para o registo formal de medidas. A validação não altera as permissões de consulta do professor autor.

## 3. Relatório de testes

| Teste | Procedimento | Resultado esperado |
|---|---|---|
| T01 — autenticação válida | Entrar com `coordenador@caderneta.local` | Abre a visão geral. |
| T02 — autenticação inválida | Introduzir palavra-passe errada | Apresenta mensagem de erro sem iniciar sessão. |
| T03 — criar turma | Preencher os campos em Turmas | A turma aparece na lista e fica na base de dados. |
| T04 — criar aluno | Preencher matrícula, nome e turma | O aluno aparece na lista. |
| T05 — ocorrência múltipla | Seleccionar dois alunos e guardar uma ocorrência | A mesma ocorrência fica associada aos dois alunos. |
| T06 — medida | Associar uma medida a uma ocorrência aprovada e a um aluno envolvido | A medida aparece na listagem; ocorrências pendentes/rejeitadas não aceitam medidas. |
| T07 — acompanhamento | Alterar estado da medida | O novo estado fica guardado. |
| T08 — histórico | Abrir histórico de um aluno com ocorrência e medida | A ocorrência e a medida correspondente aparecem no histórico individual. |
| T09 — isolamento do professor | Criar ocorrências com dois professores diferentes e entrar com cada conta | Cada professor vê apenas as ocorrências que submeteu, mesmo depois de aprovadas. |
| T10 — validação | Entrar como Coordenador e aprovar/rejeitar ocorrência pendente | O estado, o validador e a data ficam guardados. |
| T11 — bloqueio após submissão | Entrar como professor e tentar editar ou eliminar uma ocorrência submetida | Não existe opção nem operação de edição/eliminação para o professor. |
| T12 — relatórios | Entrar como Direcção | O painel apresenta indicadores; não permite alterar registos. |
| T13 — administrador | Entrar como Administrador e tentar abrir turmas/ocorrências/relatórios | Apenas a gestão de utilizadores está disponível. |
| T14 — interface móvel | Abrir a aplicação num ecrã estreito | Menu e formulários reorganizam-se para uma coluna. |

Os testes acima são o roteiro de validação manual para a equipa executar e registar. Não são apresentados como testes já executados. O código-fonte Java foi compilado com `javac --release 17` nesta preparação. O ambiente completo com SQLite não foi iniciado porque o Maven e o driver SQLite não estavam disponíveis neste ambiente; por isso, a equipa deve executar o roteiro no NetBeans antes de considerar a entrega validada.

## Nota sobre o incremento da Sprint 4

O incremento concentra-se nos módulos centrais de ocorrências, medidas e histórico, sem retirar os módulos de autenticação e gestão de turmas/alunos que vieram da Sprint 3. Contactos e reuniões ficam como funcionalidades complementares de apoio. A Sprint 5 deve ser usada para completar testes, corrigir problemas encontrados, rever acessibilidade, melhorar relatórios e fechar documentação/evidências.
