# API - Tabela Tarifária de Água

API REST desenvolvida para gerenciamento de tabelas tarifárias de consumo de água e cálculo de tarifas com base na categoria do consumidor e faixa de consumo.

---

## Tecnologias Utilizadas

- Java 21
- Spring Boot
- Spring Web
- Bean Validation (Jakarta Validation)
- Spring Data JPA
- PostgreSQL
- Flyway
- Maven
- Lombok

---

## Arquitetura

O projeto foi desenvolvido seguindo princípios de:

- Clean Architecture
- Domain-Driven Design (DDD)
- Separation of Concerns (SoC)

Estrutura principal:

```text
src/main/java
├── core
│   ├── domain
│   ├── dto
│   ├── exception
│   ├── gateway
│   └── usecase
│
├── infra
│   ├── controller
│   └── gateway/db
|         ├── entity   
│         ├── mapper
│         └── repository
└── ApiTabelaTarifariaAguaApplication
```
---

## Pré-requisitos

Antes de executar a aplicação, certifique-se de possuir:

- Java 21+
- Maven 3.9+
- PostgreSQL 15+
- IDE de sua preferência

---

## Configuração do Banco de Dados
### 1. Criar banco no PostgreSQL

```SQL
CREATE DATABASE tabela_tarifaria_agua;
```

### 2. Configurar application.properties

**Arquivo:**
```
src/main/resources/application.properties
```

**Exemplo:**
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/tabela_tarifaria_agua
spring.datasource.username=${USER_USERNAME}
spring.datasource.password=${USER_PASSWORD}

spring.jpa.hibernate.ddl-auto=validate

spring.flyway.enabled=true
spring.flyway.locations=classpath:db/migration
```
---

## Como Executar a Aplicação

**1. Clonar o repositório**
```bash
git clone <URL_DO_REPOSITORIO>
```

**2. Entrar na pasta do projeto**
```bash
cd api-tabela-tarifaria-agua
```

**3. Executar a aplicação**

**Linux / Mac**
```bash
./mvnw spring-boot:run
```

**Windows**
```
mvnw.cmd spring-boot:run
```

### Flyway

As migrations são executadas automaticamente na inicialização da aplicação.

**Arquivos localizados em:**
```
src/main/resources/db/migration
```

---
## Endpoints

**Base URL:**
```
http://localhost:8080
```

### 1. Criar Tabela Tarifária

**POST** `/api/tabelas-tarifarias`

**Request**
```JSON
{
  "nome": "Tabela Tarifaria TEST 1",
  "dataInicio": "2026-01-01T00:00:00",
  "dataFim": "2026-05-31T23:59:59",
  "categorias": [
    {
      "tipoConsumidor": "PARTICULAR",
      "faixasConsumo": [
        {
          "faixaInicio": 0,
          "faixaFim": 10,
          "valor": 0.80
        },
        {
          "faixaInicio": 11,
          "faixaFim": 20,
          "valor": 1.50
        },
        {
          "faixaInicio": 21,
          "faixaFim": 30,
          "valor": 2.20
        },
        {
          "faixaInicio": 31,
          "faixaFim": null,
          "valor": 3.10
        }
      ]
    },
    {
      "tipoConsumidor": "COMERCIAL",
      "faixasConsumo": [
        {
          "faixaInicio": 0,
          "faixaFim": 10,
          "valor": 0.95
        },
        {
          "faixaInicio": 11,
          "faixaFim": 20,
          "valor": 1.85
        },
        {
          "faixaInicio": 21,
          "faixaFim": 30,
          "valor": 2.75
        },
        {
          "faixaInicio": 31,
          "faixaFim": null,
          "valor": 3.90
        }
      ]
    },
    {
      "tipoConsumidor": "INDUSTRIAL",
      "faixasConsumo": [
        {
          "faixaInicio": 0,
          "faixaFim": 10,
          "valor": 0.95
        },
        {
          "faixaInicio": 11,
          "faixaFim": 20,
          "valor": 1.15
        },
        {
          "faixaInicio": 21,
          "faixaFim": 30,
          "valor": 2.25
        },
        {
          "faixaInicio": 31,
          "faixaFim": null,
          "valor": 3.30
        }
      ]
    },
    {
      "tipoConsumidor": "PUBLICO",
      "faixasConsumo": [
        {
          "faixaInicio": 0,
          "faixaFim": 10,
          "valor": 0.70
        },
        {
          "faixaInicio": 11,
          "faixaFim": 20,
          "valor": 1.30
        },
        {
          "faixaInicio": 21,
          "faixaFim": 30,
          "valor": 2.00
        },
        {
          "faixaInicio": 31,
          "faixaFim": null,
          "valor": 2.80
        }
      ]
    }
  ]
}
```

**Response**
```JSON
{
    "id": 1,
    "nome": "Tabela Tarifaria TEST 1",
    "dataInicio": "2026-01-01T00:00:00",
    "dataFim": "2026-05-31T23:59:59",
    "tabelaAtiva": true
}
```

### 2. Listar Tabelas Tarifárias

**GET** `/api/tabelas-tarifarias`

**Response**
```JSON
[
    {
        "id": 9,
        "nome": "Tabela Tarifaria TEST 1",
        "dataInicio": "2026-01-01T00:00:00",
        "dataFim": "2026-05-31T23:59:59",
        "tabelaAtiva": true,
        "categorias": [
            {
                "tipoConsumidor": "PARTICULAR",
                "faixasConsumo": [
                    {
                        "faixaInicio": 0,
                        "faixaFim": 10,
                        "valor": 0.80
                    },
                    {
                        "faixaInicio": 11,
                        "faixaFim": 20,
                        "valor": 1.50
                    },
                    {
                        "faixaInicio": 21,
                        "faixaFim": 30,
                        "valor": 2.20
                    },
                    {
                        "faixaInicio": 31,
                        "faixaFim": null,
                        "valor": 3.10
                    }
                ]
            },
            {
                "tipoConsumidor": "COMERCIAL",
                "faixasConsumo": [
                    {
                        "faixaInicio": 0,
                        "faixaFim": 10,
                        "valor": 0.95
                    },
                    {
                        "faixaInicio": 11,
                        "faixaFim": 20,
                        "valor": 1.85
                    },
                    {
                        "faixaInicio": 21,
                        "faixaFim": 30,
                        "valor": 2.75
                    },
                    {
                        "faixaInicio": 31,
                        "faixaFim": null,
                        "valor": 3.90
                    }
                ]
            },
            {
                "tipoConsumidor": "INDUSTRIAL",
                "faixasConsumo": [
                    {
                        "faixaInicio": 0,
                        "faixaFim": 10,
                        "valor": 0.95
                    },
                    {
                        "faixaInicio": 11,
                        "faixaFim": 20,
                        "valor": 1.15
                    },
                    {
                        "faixaInicio": 21,
                        "faixaFim": 30,
                        "valor": 2.25
                    },
                    {
                        "faixaInicio": 31,
                        "faixaFim": null,
                        "valor": 3.30
                    }
                ]
            },
            {
                "tipoConsumidor": "PUBLICO",
                "faixasConsumo": [
                    {
                        "faixaInicio": 0,
                        "faixaFim": 10,
                        "valor": 0.70
                    },
                    {
                        "faixaInicio": 11,
                        "faixaFim": 20,
                        "valor": 1.30
                    },
                    {
                        "faixaInicio": 21,
                        "faixaFim": 30,
                        "valor": 2.00
                    },
                    {
                        "faixaInicio": 31,
                        "faixaFim": null,
                        "valor": 2.80
                    }
                ]
            }
        ]
    }
]
```

### 3. Desativar Tabela Tarifária

**DELETE** `/api/tabelas-tarifarias/{id}`

**Response**
`204 No Content`

**Obs.:** O endpoint de exclusão utiliza soft delete, marcando a tabela tarifária como inativa em vez de removê-la fisicamente do banco de dados.

### 4. Calcular Tarifa

**POST** `/api/calculos`

**Request**
```JSON
{
    "categoria": "PARTICULAR",
    "consumo": 15
}
```

**Response**
```JSON
{
    "categoria": "PARTICULAR",
    "consumoTotal": 15,
    "valorTotal": 15.50,
    "detalhamento": [
        {
            "faixa": {
                "inicio": 0,
                "fim": 10
            },
            "m3Cobrados": 10,
            "valorUnitario": 0.80,
            "subtotal": 8.00
        },
        {
            "faixa": {
                "inicio": 11,
                "fim": 20
            },
            "m3Cobrados": 5,
            "valorUnitario": 1.50,
            "subtotal": 7.50
        }
    ]
}
```
---
## Tratamento de Erros

A API utiliza o padrão RFC 7807 (ProblemDetail) para respostas de erro.

**Exemplo:**
```JSON
{
  "type": "https://api.example.com/errors/validation-error",
  "title": "validation-error",
  "status": 400,
  "detail": "Dados de entrada inválidos",
  "instance": "/api/tabelas-tarifarias",
  "code": "validation-error",
  "timestamp": "2026-05-07T16:50:00Z"
}
```
---
## Como Testar a Aplicação

Foi disponibilizada uma collection do Postman contendo os endpoints da aplicação.

**Localização:**
```
/collection
```

1. Importar no Postman
2. Abrir o Postman
3. Clicar em "Import"
4. Selecionar a collection localizada na pasta: `collection/`
5. Executar os endpoints disponíveis

---
## Regras de Negócio Implementadas

- Todas as categorias de consumidor devem existir
- Faixas de consumo não podem se sobrepor
- Faixas devem ser consecutivas
- A última faixa de consumo deve possuir faixaFim = null
- Validações de domínio centralizadas nas entidades
- Soft delete de tabelas tarifárias -> tabela inativada
- Tratamento global de exceções
- Constraints de integridade no banco de dados


