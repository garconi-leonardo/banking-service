# Banking Service

Serviço de cadastro de agências bancárias desenvolvido com **Quarkus**, criado durante o curso *Java e Quarkus: desenvolva aplicações Cloud Native* da Alura e evoluído com melhorias próprias.

Antes de cadastrar uma agência, o serviço consulta uma API externa de situação cadastral pelo CNPJ. Só agências com situação **ATIVO** são gravadas.

## Stack

- Java 21 e Quarkus 3
- Quarkus REST e REST Client
- Hibernate ORM com Panache e PostgreSQL
- Micrometer com Prometheus
- JUnit 5 e Mockito (`@QuarkusTest`)
- Docker e Docker Compose

## Endpoints

| Método | Caminho | Descrição |
|---|---|---|
| POST | `/agencias` | Cadastra a agência após validar o CNPJ |
| GET | `/agencias/{id}` | Busca por ID (404 se não existir) |
| PUT | `/agencias/{id}` | Atualiza nome, razão social e CNPJ |
| DELETE | `/agencias/{id}` | Remove a agência |
| GET | `/metrics` | Métricas no formato Prometheus |

Métricas de negócio expostas: `agencia_adicionada_count` e `agencia_nao_adicionada_count`.

## Como executar

Modo de desenvolvimento (o Quarkus sobe um PostgreSQL com Dev Services se o Docker estiver ativo):

```bash
./mvnw quarkus:dev
```

Com Docker Compose (aplicação, PostgreSQL e Prometheus):

```bash
./mvnw package
docker compose up --build
```

A API de situação cadastral deve estar disponível em `http://localhost:8181`.

Testes:

```bash
./mvnw test
```

## Configuração

| Variável | Descrição |
|---|---|
| `QUARKUS_CLIENT_HTTP` / `QUARKUS_CLIENT_HTTP_PORT` | Host e porta da API de situação cadastral |
| `QUARKUS_DATASOURCE_HOST` / `QUARKUS_DATASOURCE_PORT` | Host e porta do PostgreSQL |
| `QUARKUS_DATASOURCE_USERNAME` / `QUARKUS_DATASOURCE_PASSWORD` | Credenciais do banco |
