# CEP Enrichment API

API REST desenvolvida em **Java 21** e **Spring Boot** para consulta, enriquecimento e cache de endereços brasileiros a partir do CEP.

A aplicação segue uma estratégia de *cache-aside*: consulta primeiro o banco de dados **PostgreSQL (Supabase)**; caso o CEP ainda não exista localmente, busca os dados na API externa **ViaCEP** via **OpenFeign**, persiste o registro para consultas futuras e retorna a resposta enriquecida.

## Demo online (Swagger UI)

A API está hospedada em produção no **Render** (via Docker) e integrada ao **PostgreSQL** no **Supabase**:

- **Documentação interativa (Swagger UI):** [https://cep-enrichment-api.onrender.com/swagger-ui/index.html](https://cep-enrichment-api.onrender.com/swagger-ui/index.html)
- **URL base da API:** `https://cep-enrichment-api.onrender.com`

> *Nota: por estar no plano gratuito do Render, a instância entra em repouso após inatividade. O primeiro acesso pode levar cerca de 30 segundos para acordar.*

## Tecnologias

- **Java 21** & **Spring Boot**
- **Spring Data JPA** & **PostgreSQL** (Supabase)
- **Spring Cloud OpenFeign** (integração com ViaCEP)
- **SpringDoc OpenAPI / Swagger UI**
- **Docker** (build multi-stage)
- **Maven**
- **Render** (deploy em nuvem)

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

### Exemplo de requisição

```bash
curl [https://cep-enrichment-api.onrender.com/v1/enderecos/01001000](https://cep-enrichment-api.onrender.com/v1/enderecos/01001000)
