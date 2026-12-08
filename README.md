# Product Lookup API

A Java 17 and Spring Boot REST API that lists sample products and looks them up by SKU. Product data lives in an in-memory Java map.

## Run locally

From the project root, where `pom.xml` and `mvnw` are located, start the app on port 8081:

```bash
./mvnw spring-boot:run '-Dspring-boot.run.arguments=--server.port=8081'
```

Keep the app running and use a second terminal for the requests below.

## API endpoints

| Method and path | Response |
| --- | --- |
| `GET /products` | `200 OK` with a JSON array containing `A100` (Notebook), `B200` (Pencil), and `C300` (Eraser). The order may vary. |
| `GET /products/{sku}` | `200 OK` with a product for an exact, case-sensitive SKU match. An unknown SKU returns `404 Not Found` with an empty body. |
| `GET /products/SKU123` | `200 OK` with Safety Gloves. This dedicated route returns a product defined in the controller. The list endpoint reads from the service map, so its response excludes `SKU123`. |

List the products, look up a known SKU, and try an unknown SKU:

```bash
curl -i http://localhost:8081/products
curl -i http://localhost:8081/products/C300
curl -i http://localhost:8081/products/D400
```

The `C300` response body is:

```json
{"sku":"C300","name":"Eraser"}
```

## How the code is organized

- `ProductLookupApiApplication` starts Spring Boot.
- `ProductController` handles HTTP requests. Spring gives it a `ProductService` through the constructor. The dynamic lookup reads the SKU from the URL and translates the service result into a `200` or `404`.
- `ProductService` stores products in a `Map<String, Product>`. It looks up a product by SKU and copies the map values into a list for `GET /products`.
- `Product` is a Java record with two fields, `sku` and `name`.

## Run the tests

```bash
./mvnw test
```

The source contains five tests across two classes:

- `ProductServiceTest` checks that `C300` returns Eraser, `B200` returns Pencil, an unknown SKU returns `null`, and the service list contains three products.
- `ProductLookupApiApplicationTests` checks that the Spring Boot application context loads.

Use the `curl` examples above to check HTTP responses manually.
