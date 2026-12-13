# Casos de uso — Caderneta Digital (versão actualizada)

## Actores e responsabilidades

- **Administrador:** autentica-se e gere exclusivamente utilizadores, contas e perfis. Não gere turmas, cursos, turnos, alunos nem ocorrências. Quando necessita de informação, solicita o relatório ao Coordenador fora do fluxo de consulta da Direcção.
- **Coordenador de Turno:** gere turmas e alunos; regista e consulta todas as ocorrências; valida ou rejeita ocorrências; regista medidas e decisões; acompanha medidas; consulta o histórico individual; regista contactos e reuniões; prepara relatórios e indicadores.
- **Professor:** regista ocorrências, associa alunos já existentes, indica testemunhas/intervenientes e consulta apenas as ocorrências que submeteu. Depois de submeter, não pode editar nem eliminar o registo. A aprovação pelo Coordenador não altera a visibilidade: os outros professores não passam a ver a ocorrência.
- **Direcção:** consulta relatórios e indicadores preparados a partir dos dados da caderneta. Não altera os registos operacionais.

## Estados de uma ocorrência

1. **PENDENTE:** submetida e à espera de validação do Coordenador.
2. **APROVADA:** validada pelo Coordenador; pode seguir para registo e acompanhamento formal de medidas.
3. **REJEITADA:** não validada; a decisão e a observação do Coordenador ficam registadas.

A aplicação guarda o utilizador que criou a ocorrência, o utilizador que a validou e a data da validação. O professor autor continua a consultar o seu registo em qualquer destes estados.

## Diagrama textual (Mermaid)

```mermaid
flowchart LR
  A[Administrador] --> L((Autenticar-se))
  A --> U((Gerir utilizadores, contas e perfis))
  C[Coordenador] --> L
  C --> T((Gerir turmas, cursos e turnos))
  C --> S((Cadastrar e consultar alunos))
  C --> R((Registar ocorrência))
  C --> V((Consultar todas as ocorrências))
  C --> W((Validar ou rejeitar ocorrência))
  C --> M((Registar medidas e decisões))
  C --> F((Acompanhar medidas))
  C --> H((Consultar histórico do aluno))
  C --> P((Preparar relatórios e indicadores))
  C --> K((Registar contactos e reuniões))
  P --> D[Direcção]
  D --> L
  D --> Q((Consultar relatórios e indicadores))
  Pr[Professor] --> L
  Pr --> R
  Pr --> X((Associar alunos existentes e testemunhas))
  Pr --> O((Consultar apenas as próprias ocorrências))
```

## Regras de acesso essenciais

- A consulta do professor é filtrada pelo identificador do utilizador autenticado (`criado_por`). Não depende do estado da ocorrência.
- O Coordenador consulta todas as ocorrências e é o único perfil que as valida ou rejeita.
- A submissão não disponibiliza a ocorrência aos restantes professores.
- Não existe operação de edição ou eliminação de ocorrências pelo professor depois da submissão.
- A Direcção tem acesso de consulta aos relatórios; o Administrador não tem acesso directo a esse painel e solicita os relatórios ao Coordenador.
