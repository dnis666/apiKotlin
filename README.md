# Customer Product API

API REST para gerenciamento de clientes e produtos, criada com Kotlin, Spring Boot 3 e Gradle Kotlin DSL. O projeto foi estruturado como peça de portfólio para demonstrar arquitetura em camadas, boas práticas REST, validação de entrada, persistência com JPA, documentação OpenAPI e execução com Docker.

## Tecnologias utilizadas

- Kotlin 2.2
- Java 21
- Spring Boot 3.5
- Spring Web
- Spring Validation
- Spring Data JPA
- H2 Database
- Gradle Kotlin DSL
- Springdoc OpenAPI / Swagger UI
- Docker e Docker Compose
- JUnit 5 e MockMvc

## Como executar localmente

Pré-requisitos:

- Java 21 instalado

Execute:

```bash
./gradlew bootRun
```

A aplicação ficará disponível em:

```text
http://localhost:8080
```

## Como executar com Docker

Pré-requisitos:

- Docker
- Docker Compose

Execute:

```bash
docker compose up --build
```

A aplicação ficará disponível em:

```text
http://localhost:8080
```

## Documentação Swagger

Após iniciar a aplicação, acesse:

```text
http://localhost:8080/swagger-ui.html
```

ou:

```text
http://localhost:8080/swagger-ui/index.html
```

## H2 Console

Após iniciar a aplicação, acesse:

```text
http://localhost:8080/h2-console
```

Configurações:

```text
JDBC URL: jdbc:h2:mem:customerproductdb
User Name: sa
Password:
```

As tabelas são criadas automaticamente pelo JPA e a aplicação adiciona registros de exemplo na inicialização.

## Endpoints disponíveis

| Método | Endpoint | Descrição |
| --- | --- | --- |
| GET | `/api/customers` | Lista clientes |
| POST | `/api/customers` | Cria cliente |
| GET | `/api/products` | Lista produtos |
| POST | `/api/products` | Cria produto |

## Exemplos de uso

### Criar cliente

Request:

```http
POST /api/customers
Content-Type: application/json
```

```json
{
  "name": "João Silva",
  "email": "joao@email.com",
  "phone": "31999999999"
}
```

Response `201 Created`:

```json
{
  "id": 1,
  "name": "João Silva",
  "email": "joao@email.com",
  "phone": "31999999999"
}
```

### Listar clientes

Request:

```http
GET /api/customers
```

Response `200 OK`:

```json
[
  {
    "id": 1,
    "name": "João Silva",
    "email": "joao@email.com",
    "phone": "31999999999"
  }
]
```

### Criar produto

Request:

```http
POST /api/products
Content-Type: application/json
```

```json
{
  "name": "Notebook Dell",
  "description": "Notebook para desenvolvimento",
  "price": 4500.00,
  "stock": 10
}
```

Response `201 Created`:

```json
{
  "id": 1,
  "name": "Notebook Dell",
  "description": "Notebook para desenvolvimento",
  "price": 4500.00,
  "stock": 10
}
```

### Listar produtos

Request:

```http
GET /api/products
```

Response `200 OK`:

```json
[
  {
    "id": 1,
    "name": "Notebook Dell",
    "description": "Notebook para desenvolvimento",
    "price": 4500.00,
    "stock": 10
  }
]
```

## Tratamento de erros

Erros são tratados globalmente com `@RestControllerAdvice`, retornando um formato padronizado:

```json
{
  "timestamp": "2026-01-01T12:00:00",
  "status": 400,
  "error": "Validation Error",
  "message": "Name must not be blank"
}
```

Exemplo de erro de validação:

```json
{
  "timestamp": "2026-06-14T10:30:00",
  "status": 400,
  "error": "Validation Error",
  "message": "Name must not be blank; Email must be valid"
}
```

## Estrutura do projeto

```text
src/main/kotlin/com/portfolio/customerproductapi
├── config
├── controller
├── dto
├── entity
├── exception
├── mapper
├── repository
├── service
└── validation
```

Responsabilidades:

- `controller`: expõe os endpoints REST.
- `service`: concentra regras de aplicação e transações.
- `repository`: abstrai o acesso ao banco via Spring Data JPA.
- `entity`: representa as tabelas gerenciadas pelo JPA.
- `dto`: define contratos de entrada e saída da API.
- `mapper`: converte DTOs em entidades e entidades em responses.
- `exception`: centraliza o tratamento global de erros.
- `config`: agrupa configurações de OpenAPI e carga inicial de dados.
- `validation`: concentra mensagens e padrões de validação.

## Validações implementadas

Clientes:

- Nome obrigatório.
- Nome com mínimo de 3 caracteres.
- E-mail obrigatório.
- E-mail em formato válido.
- Telefone obrigatório.

Produtos:

- Nome obrigatório.
- Nome com mínimo de 3 caracteres.
- Preço obrigatório e maior que zero.
- Estoque obrigatório e não negativo.

## Testes

Execute:

```bash
./gradlew test
```

Os testes de integração usam `MockMvc` para validar criação, listagem e respostas de erro dos endpoints principais.

## Estrutura de commits sugerida

Uma sequência profissional para publicar este projeto no GitHub:

```text
chore: bootstrap Kotlin Spring Boot project
feat: add customer domain and REST endpoints
feat: add product domain and REST endpoints
feat: configure validation and global exception handling
feat: configure H2 database and sample data
docs: add OpenAPI configuration and README documentation
test: add customer and product integration tests
chore: add Docker and Docker Compose support
```

## Diferenciais para avaliação

- API não retorna entidades diretamente.
- Injeção por construtor em todos os componentes Spring.
- DTOs com validação usando Jakarta Validation.
- Tratamento global de exceções com contrato consistente.
- Persistência JPA com banco em memória H2 para execução imediata.
- Swagger UI disponível para exploração manual da API.
- Dockerfile multi-stage para build e execução com Java 21.
- Testes de integração cobrindo os principais fluxos.
