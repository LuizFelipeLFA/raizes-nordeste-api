# API Raizes do Nordeste - Projeto Back-End

Este projeto é a entrega da atividade prática da trilha de Back-End. Consiste numa API RESTful desenvolvida em Java com Spring Boot para gerir pedidos de uma franquia de restaurantes, incluindo autenticação, regras de multicanalidade e integração simulada de pagamentos.

## Tecnologias Utilizadas
- Java 17
- Spring Boot 3.x
- PostgreSQL
- Spring Data JPA (Hibernate)
- Spring Security + JWT (JSON Web Tokens)
- BCrypt (Criptografia de senhas)
- Swagger / OpenAPI (Documentacao)

## Pre-requisitos
Para executar este projeto localmente, e necessario ter instalado:
- Java 17 (JDK) ou superior
- Maven
- PostgreSQL

## Como Executar o Projeto

1. Clone este repositorio.
2. Abra o PostgreSQL (pgAdmin) e crie um banco de dados vazio chamado `raizes_nordeste_db`.
3. Navegue ate a pasta `src/main/resources` e abra o arquivo `application.properties`. Altere as credenciais (`spring.datasource.username` e `spring.datasource.password`) para o seu usuario e senha locais do PostgreSQL.
4. Na raiz do projeto, execute o comando Maven para iniciar a aplicacao:
   `mvn spring-boot:run`
5. O Hibernate ira criar as tabelas automaticamente e o arquivo `TestConfig` ira popular o banco com os produtos e o usuario de teste.

## Documentacao da API (Swagger)
Com a aplicacao em execucao, acesse a documentacao interativa no seu navegador atraves da URL:
`http://localhost:8080/swagger-ui/index.html`

## Testes (Postman)
Na raiz deste repositorio encontra-se o arquivo `.json` da colecao do Postman (`API Raizes do Nordeste - Testes.json`).
Para testar a API:
1. Abra o Postman.
2. Va em File > Import e selecione o arquivo JSON.
3. Execute a requisicao de Login para obter o Token JWT.
4. Utilize o Token nas demais requisicoes que exigem autenticacao.

*Fiz uma cópia do `.json` em caso de erro de importação da principal.