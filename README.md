# Sistema de Gerenciamento de Produtos e Categorias

API REST desenvolvida com **Spring Boot, JPA, Hibernate e H2** para gerenciamento de produtos e categorias.

## Funcionalidades

* Cadastro de produtos e categorias
* Relacionamento ManyToOne entre Produto e Categoria
* Consultas com JPQL
* Filtro por nome
* Paginação
* Ordenação crescente e decrescente
* Persistência com Spring Data JPA
* Banco de dados H2

## Como executar

1. Clone o repositório.
2. Abra o projeto no IntelliJ IDEA.
3. Execute `SistemaDeGerenciamentoApplication`.
4. Utilize o Postman para testar os endpoints.

## Principais endpoints

* `GET /produtos`
* `GET /produtos/{id}`
* `POST /produtos`
* `DELETE /produtos/{id}`
* `GET /categorias`
* `GET /categorias/{id}`
* `POST /categorias`
* `DELETE /categorias/{id}`

### Exemplos

`GET /produtos?page=0&size=2`

`GET /produtos?nome=teclado&ordem=desc`
