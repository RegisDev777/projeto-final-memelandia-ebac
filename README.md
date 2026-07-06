# Projeto Final EBAC — MemeLandia

Projeto final do curso de Back-end Java da EBAC.

O objetivo foi desmembrar a aplicação monolítica MemeLandia em três microserviços independentes:

- `memelandia-usuario` — gerenciamento de usuários;
- `memelandia-categoria` — gerenciamento de categorias de memes;
- `memelandia-meme` — gerenciamento de memes.

## Tecnologias

- Java 21
- Spring Boot 3.1.0
- Spring Web
- Spring Data JPA
- H2 Database
- Maven

## Portas

| Serviço | Porta |
|---|---:|
| Usuário | 8081 |
| Categoria | 8082 |
| Meme | 8083 |

## Como executar

Na raiz do projeto, abra três terminais e execute um serviço em cada terminal:

```bash
mvn -f memelandia-usuario/pom.xml spring-boot:run
```

```bash
mvn -f memelandia-categoria/pom.xml spring-boot:run
```

```bash
mvn -f memelandia-meme/pom.xml spring-boot:run
```

## Endpoints principais

### Usuários — porta 8081

- `GET /memelandia/usuarios`
- `POST /memelandia/usuarios`
- `PUT /memelandia/usuarios/{id}`

### Categorias — porta 8082

- `GET /memelandia/categorias`
- `POST /memelandia/categorias`

### Memes — porta 8083

- `GET /memelandia/memes`
- `POST /memelandia/memes`

## Arquitetura

Cada microserviço possui sua própria aplicação Spring Boot, camada de controller, service, repository, entidade e banco H2 independente.

As relações que antes existiam dentro do monólito foram desacopladas. Nos serviços de categoria e meme, referências a dados externos são mantidas por IDs, evitando dependência direta de entidades pertencentes a outros serviços.
