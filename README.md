# Exercício 3 — Integração Spark

CRUD de produtos em Java, baseado no Exercício 2, agora com formulário HTML, Spark Framework, Maven e PostgreSQL.

## Executar

1. Crie o banco de dados ex_03 no PostgreSQL (separado do banco do exercício anterior).
2. Execute o arquivo banco.sql dentro desse banco.
3. No Eclipse, importe a pasta como Existing Maven Projects.
4. Em Run Configurations > Java Application > Environment, configure DB_PASSWORD com a senha local do PostgreSQL. Opcionalmente configure DB_USER e DB_URL (padrões: postgres e jdbc:postgresql://localhost:5432/ex_03).
5. Execute ex03.Main como Java Application.
6. Abra http://localhost:4567 no navegador.

Também é possível executar pelo CMD, na pasta do projeto, depois de configurar DB_PASSWORD localmente:

    mvn compile exec:java

A página permite inserir, listar, atualizar e excluir produtos. Para atualizar ou excluir, informe o ID exibido na tabela. Não publique a senha do banco no GitHub.

Requer JDK 17 ou superior, Maven e PostgreSQL.

## Referências

- Spark Framework: https://sparkjava.com/
- Exercício 2: https://github.com/vitor550/ex_02
