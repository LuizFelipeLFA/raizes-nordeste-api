# 🌵 Raízes Nordeste API

API REST desenvolvida em **Java + Spring Boot** para gerenciamento de pedidos de uma franquia de restaurantes, contemplando autenticação via JWT, controle de estoque, pedidos multicanais e integração simulada com gateway de pagamento.

> Projeto desenvolvido para a disciplina de Back-End.

---

# 🚀 Tecnologias Utilizadas

- Java 17
- Spring Boot 3.x
- Spring Security
- JWT (JSON Web Token)
- Spring Data JPA (Hibernate)
- PostgreSQL
- BCrypt
- Bean Validation
- Swagger / OpenAPI
- Maven

---

# 📋 Funcionalidades

- ✅ Autenticação de usuários com JWT e senhas criptografadas (BCrypt)
- ✅ Criação de pedidos multicanais (APP, TOTEM, BALCAO, PICKUP, WEB)
- ✅ Controle e validação transacional de estoque
- ✅ Cálculo automático do valor do pedido
- ✅ Integração simulada com gateway de pagamento (Mock)
- ✅ Tratamento global de exceções padronizado
- ✅ Validação de dados (Bean Validation)
- ✅ Documentação da API com Swagger UI
- ✅ Coleção de testes validada no Postman

---

# ⚙️ Pré-requisitos

Antes de executar o projeto, é necessário possuir instalado:

- Java 17 (JDK) ou superior
- Maven
- PostgreSQL

---

# ▶️ Como executar

### 1. Clone o repositório

```bash
git clone https://github.com/LuizFelipeLFA/raizes-nordeste-api.git
```

### 2. Crie o banco

Crie um banco PostgreSQL chamado:

```
raizes_nordeste_db
```
comando para criar:
```
CREATE DATABASE raizes_nordeste_db;
```

### 3. Configure o banco

Abra o arquivo:

```
src/main/resources/application.properties
```

Configure:

```properties
spring.datasource.username=SEU_USUARIO
spring.datasource.password=SUA_SENHA
```

### 4. Execute o projeto

```bash
mvn spring-boot:run
```

Ao iniciar, o Hibernate criará automaticamente as tabelas e a classe `TestConfig` realizará a carga inicial de dados.

---

# 📚 Documentação da API

Com a aplicação em execução, acesse:

```
http://localhost:8080/swagger-ui/index.html
```

A documentação permite:

- visualizar todos os endpoints;
- testar requisições;
- autenticar utilizando JWT pelo botão **Authorize**.

---

# 🧪 Testes com Postman

Na raiz do projeto encontram-se as coleções do Postman.

## Importação

1. Abra o Postman.
2. Clique em **Import**.
3. Selecione a coleção principal.

## Fluxo recomendado

1. Crie uma variável de coleção chamada `base_url` com o valor:

   ```
   http://localhost:8080
   ```
2. Crie outra variável de coleção chamada `token` vazia:

3. Execute o endpoint **Login**.
4. O token JWT será salvo automaticamente na Collection.
5. Execute os demais endpoints normalmente.

---

# 🔐 Autenticação

Os endpoints protegidos utilizam autenticação **Bearer Token (JWT)**.

Exemplo:

```
Authorization: Bearer <seu_token>
```

---

# 👨‍💻 Autor

**Luiz Felipe Avelar Oliveira**

Projeto acadêmico desenvolvido para a disciplina de Back-End.