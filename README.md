# Ecommerce Microservices (sample)

This archive contains three minimal Spring Boot microservices (Products, Users, Cart), a Docker Compose for MySQL + Elasticsearch, SQL schema files, and example endpoints.

## Services
- product-service: REST endpoints + GraphQL + Elasticsearch indexing
  - GET  /api/products
  - GET  /api/products/{id}
  - GET  /api/products/{id}/description
  - POST /api/products
  - GraphQL endpoint: POST /graphql with queries `productById` and `products`
- user-service: user registration and retrieval
  - POST /api/users/register
  - GET  /api/users/{id}
- cart-service: cart add and get
  - POST /api/cart/add
  - GET  /api/cart/{userId}

## Local quickstart
1. Start MySQL and Elasticsearch:
   ```bash
   docker-compose up -d
   ```
   This creates databases and sample tables from `sql-schemas/`.

2. From IntelliJ / terminal, import each service as a Maven project and run `ProductApplication`, `UserApplication`, `CartApplication`.

3. Each service uses MySQL on `localhost:3306` and Elasticsearch at `http://localhost:9200`.
   - product-service uses database `products_db`
   - user-service uses `users_db`
   - cart-service uses `cart_db`

## Notes
- These are minimal example services to get you started — not production-ready.
- You can build each service with `./mvnw package` (if you add mvnw) or with your local Maven.
