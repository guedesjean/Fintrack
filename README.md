# FinTrack Microservices

Plataforma backend de gestão financeira pessoal desenvolvida com Java, Spring Boot e arquitetura de microsserviços.

## Objetivo

O projeto permite cadastrar usuários, carteiras, categorias, transações financeiras e notificações, simulando um ambiente backend profissional com autenticação, integração entre serviços, testes, Docker e CI/CD.

## Tecnologias

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Security
- JWT
- PostgreSQL
- Flyway
- Docker
- Docker Compose
- JUnit 5
- Mockito
- GitHub Actions
- Swagger/OpenAPI

## Microsserviços

| Serviço | Porta | Responsabilidade |
|---|---:|---|
| auth-service | 8081 | Cadastro, login e JWT |
| user-service | 8082 | Perfil do usuário |
| wallet-service | 8083 | Carteiras e saldo |
| category-service | 8084 | Categorias financeiras |
| transaction-service | 8085 | Receitas, despesas e resumo mensal |
| notification-service | 8086 | Notificações |

## Como executar

```bash
docker compose up --build
```

## Fluxo básico de uso

1. Criar usuário em `POST /auth/register`
2. Fazer login em `POST /auth/login`
3. Copiar o token JWT
4. Usar o header:

```http
Authorization: Bearer SEU_TOKEN
```

5. Criar carteira em `POST /wallets`
6. Criar categoria em `POST /categories`
7. Criar transação em `POST /transactions`
8. Consultar resumo mensal em `GET /transactions/monthly-summary?year=2026&month=5`

## Exemplos de payload

### Cadastro

```json
{
  "name": "Jean Guedes",
  "email": "jean@email.com",
  "password": "123456"
}
```

### Login

```json
{
  "email": "jean@email.com",
  "password": "123456"
}
```

### Carteira

```json
{
  "name": "Conta Corrente",
  "initialBalance": 1000.00
}
```

### Categoria

```json
{
  "name": "Alimentação",
  "type": "EXPENSE"
}
```

### Transação

```json
{
  "walletId": 1,
  "categoryId": 1,
  "amount": 150.00,
  "type": "EXPENSE",
  "transactionDate": "2026-05-04",
  "description": "Mercado"
}
```

## Swagger

- Auth: http://localhost:8081/swagger-ui.html
- User: http://localhost:8082/swagger-ui.html
- Wallet: http://localhost:8083/swagger-ui.html
- Category: http://localhost:8084/swagger-ui.html
- Transaction: http://localhost:8085/swagger-ui.html
- Notification: http://localhost:8086/swagger-ui.html

## Conceitos aplicados

- Arquitetura de microsserviços
- APIs REST
- Autenticação JWT
- Segurança com Spring Security
- Banco separado por serviço
- Migrations com Flyway
- Comunicação entre serviços via REST
- Testes automatizados
- Containerização com Docker
- Pipeline CI/CD com GitHub Actions
