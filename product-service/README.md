# product-service (minimal)
This is a minimal Spring Boot product-service example prewired with:
- Spring Data JPA (MySQL)
- Spring Data Elasticsearch (HTTP, no TLS in this example)
- REST controller with search endpoint

## Quick start
1. Ensure MySQL is running and reachable at `127.0.0.1:3306` with user `root` and password `root` (or update `application.yml`). Create database `products_db` or let the app create it.
2. Ensure Elasticsearch is running on `http://localhost:9200` (HTTP, no TLS).
3. Build and run:
   ```bash
   mvn -U clean package
   mvn spring-boot:run
   ```
4. Test:
   - Create product: `POST http://localhost:8081/api/products` with JSON `{ "name":"X", "description":"Y", "price":9.99 }`
   - Search: `GET http://localhost:8081/api/products/search?q=X`

Notes: This is a minimal example for local development. Do not use the example passwords or HTTP ES in production.
