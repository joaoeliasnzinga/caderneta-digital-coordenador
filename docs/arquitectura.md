# Arquitectura da aplicação

A aplicação está organizada por responsabilidades, mantendo o fluxo simples para uma equipa que está a aprender Java e JDBC.

1. **Interface web:** HTML gerado pelo servidor e CSS responsivo. Os formulários enviam pedidos HTTP.
2. **Main:** inicia o servidor HTTP, identifica a sessão, aplica verificações de perfil e encaminha cada pedido.
3. **Service:** concentra as regras de negócio, validações e operações JDBC desta primeira versão.
4. **Repository:** contém a base comum de ligação para separar gradualmente o SQL por entidade, sem obrigar a alterar o funcionamento do incremento.
5. **Model:** records Java para representar os principais dados.
6. **DatabaseConfig:** abre a ligação SQLite e activa as chaves estrangeiras.

A base de dados usa relações explícitas. A tabela `ocorrencia_alunos` resolve a relação muitos-para-muitos entre ocorrências e alunos: uma ocorrência pode envolver vários alunos e cada aluno pode aparecer em várias ocorrências. As medidas são associadas a uma ocorrência e a um aluno.

## Decisões técnicas
- Java 17 e servidor HTTP incluído no JDK: reduz a quantidade de ferramentas externas.
- JDBC e SQLite: base relacional local, fácil de transportar para a demonstração.
- PBKDF2WithHmacSHA256 com salt aleatório para derivar o hash da palavra-passe.
- HTML/CSS sem framework de front-end: facilita a leitura e a explicação em defesa.

## Limitações conhecidas desta versão académica
- A sessão é mantida em memória; reiniciar o servidor termina as sessões abertas.
- A aplicação foi preparada para demonstração local. Antes de publicação na Internet, é necessário acrescentar HTTPS, protecção CSRF, limitação de tentativas de login, expiração de sessão e gestão de segredos.
- A área de contactos e reuniões permite registar dados; a listagem e os lembretes automáticos podem ser aprofundados na Sprint 5.
- O histórico individual apresenta as ocorrências associadas; a apresentação das medidas e dos contactos no mesmo ecrã pode ser melhorada na Sprint 5.
