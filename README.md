
# priacc-enterprise-platform

Multi-module Spring Boot microservices sample:
- common: shared security & jwt utilities
- employee-service: HR microservice (port 8081)
- finance-service: Finance microservice (port 8082) with Kafka producer
- sales-service: Sales microservice (port 8083) with Kafka producer
- api-gateway: Spring Cloud Gateway (port 8080)

Included:
- JWT utilities + filter
- HATEOAS-based controllers for Employee & Sales
- Kafka integration (finance/sales produce events)
- Dockerfiles + docker-compose with MySQL, Kafka, Zookeeper, Redis
- Basic Maven pom placeholders

How to build:
- From repo root: `mvn -T1C clean package` then `docker-compose up --build`
- You will need to adjust versions, application.yml and other settings for production.

This is a starter scaffold to implement full features (Redis caching, Swagger, ELK/Loki config).
