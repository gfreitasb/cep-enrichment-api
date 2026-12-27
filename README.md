# CEP Enrichment API

API REST desenvolvida em **Java** e **Spring Boot** para consulta, enriquecimento e cache de endereços brasileiros a partir do CEP.

A aplicação segue uma estratégia de *cache-aside*: consulta primeiro o banco de dados **PostgreSQL**; caso o CEP ainda não exista localmente, busca os dados na API externa **ViaCEP** via **OpenFeign**, persiste o registro para consultas futuras e retorna a resposta enriquecida.

## Tecnologias

- **Java 27** & **Spring Boot**
- **Spring Data JPA** & **PostgreSQL**
- **Spring Cloud OpenFeign** (integração com ViaCEP)
- **SpringDoc OpenAPI / Swagger UI**
- **Docker** (build multi-stage)
- **Maven**

## Arquitetura

O projeto está organizado em camadas:
- `client` — cliente declarativo OpenFeign para a ViaCEP
- `controller` — endpoints REST e documentação Swagger
- `dto` — objetos de transferência de dados
- `exception` — tratamento global de exceções (`@RestControllerAdvice`)
- `model` — entidade JPA `Endereco`
- `repository` — persistência no PostgreSQL
- `service` — regra de negócio (consulta local → fallback ViaCEP → cache)

## Endpoints

| Método | Rota | Descrição |
| :--- | :--- | :--- |
| `GET` | `/v1/enderecos/{cep}` | Consulta o endereço pelo CEP (com cache no PostgreSQL) |

### Exemplos de resposta

- **`200 OK`**: retorna os dados do endereço (logradouro, bairro, localidade, UF, etc.).
- **`400 Bad Request`**: CEP inexistente ou inválido, com corpo padronizado:
  ```json
  {
    "timestamp": "2026-12-27T12:54:01.6176369",
    "status": 400,
    "error": "Requisição inválida",
    "message": "CEP não encontrado: 58400000"
  }
