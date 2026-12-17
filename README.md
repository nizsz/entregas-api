# Entregas API

API REST desenvolvida em **Java** e **Spring Boot** para gerenciamento de entregas (operações CRUD com persistência em banco **H2** em memória).

## Tecnologias utilizadas
- Java
- Spring Boot (Spring Web, Spring Data JPA)
- H2 Database
- Maven

## Como rodar o projeto
Na raiz do repositório, execute no terminal:

```bash
./mvnw spring-boot:run
```

*(No Windows PowerShell, utilize `.\mvnw.cmd spring-boot:run`.)*

A aplicação ficará disponível em `http://localhost:8080`.

## Endpoints

### `POST /entregas`
Cadastra uma nova entrega.

Exemplo de corpo (JSON):
```json
{
  "bairro": "Bom Retiro",
  "status": "FINALIZADA",
  "valor": 14.50,
  "data": "2026-12-17"
}
```

### `GET /entregas`
Lista todas as entregas cadastradas.

### `PUT /entregas/{id}`
Atualiza os dados ou o status (`PENDENTE`, `FINALIZADA`, `CANCELADA`) de uma entrega existente pelo `id`.

Exemplo de corpo (JSON):
```json
{
  "status": "FINALIZADA",
  "valor": 18.00
}
```

### `DELETE /entregas/{id}`
Remove uma entrega pelo `id`.

## Autor
Desenvolvido por **Matheus Oliveira Ramos** (`github.com/nizsz`) — estudante de Análise e Desenvolvimento de Sistemas (ADS).
