# Order Management Microservices

A production-style Order Management System built using Java, Spring Boot, MySQL, Kafka, Redis, Docker, and Kubernetes.

The project demonstrates a microservices architecture with synchronous REST communication and asynchronous event-driven communication using Apache Kafka.

## Architecture

```text
                         Client
                           |
                           v
                    +--------------+
                    | API Gateway  |
                    |    :8085     |
                    +------+-------+
                           |
              +------------+------------+
              |                         |
              v                         v
       +-------------+           +-------------+
       |   Product   |<---REST---|    Order    |
       |   Service   |           |   Service   |
       |    :8080    |           |    :8081    |
       +------+------+           +------+------+
              |                         |
            MySQL                    MySQL
              |                         |
            Redis                     Kafka
                                        |
                                        v
                                 +-------------+
                                 |   Payment   |
                                 |   Service   |
                                 |    :8082    |
                                 +------+------+
                                        |
                                      Kafka
                                        |
                                        v
                                 +-------------+
                                 | Notification|
                                 |   Service   |
                                 +-------------+


Services
Product Service
Product CRUD operations
Product stock management
MySQL persistence
Redis caching
Bean Validation
Global exception handling

Port: 8080

Order Service
Create and retrieve orders
Order item management
Calculates order total
Validates product and stock through Product Service
Publishes OrderCreated Kafka events
Updates order status based on payment result

Port: 8081

Payment Service
Consumes OrderCreated events
Simulates payment processing
Stores payment information
Publishes PaymentSuccessful events

Port: 8082

Notification Service
Consumes payment events from Kafka
Simulates sending payment notifications
No database required
API Gateway
Single entry point for clients
Routes requests to Product and Order services

Port: 8085

Technology Stack
Java 21
Spring Boot 4
Spring Data JPA
Spring Validation
Spring Kafka
Spring Cloud Gateway
MySQL 8
Redis 7
Apache Kafka 4
Maven
Docker
Kubernetes
Communication
Synchronous Communication

Order Service communicates with Product Service using REST.

Order Service
     |
     | GET product
     v
Product Service
     |
     v
Product details + stock

The Order Service uses the product price returned by Product Service to calculate the order total.

Asynchronous Communication

Kafka is used for payment processing.

Order Service
     |
     | OrderCreated
     v
   Kafka
     |
     v
Payment Service
     |
     | PaymentSuccessful
     v
   Kafka
     |
     +--------------------+
     |                    |
     v                    v
Order Service       Notification Service
     |
     v
Order status = PAID
Redis Caching

Product Service caches product responses using Redis.

GET /api/product/1
        |
        v
      Redis
        |
   cache hit?
    /      \
  Yes       No
   |         |
   v         v
 Return    MySQL
           |
           v
        Redis
           |
           v
        Return

Product updates and deletes evict the corresponding Redis cache entry.

Databases

Each service owns its own database.

Product Service  -> product_db
Order Service    -> order_db
Payment Service  -> payment_db

Services do not share JPA entities or database tables.

Project Structure
order-management/
│
├── product-service/
├── order-service/
├── payment-service/
├── notification-service/
├── api-gateway/
│
├── docker/
│   └── kafka/
│
├── k8s/
│   ├── namespace.yaml
│   ├── configmap.yaml
│   ├── secret.yaml
│   ├── product-service.yaml
│   ├── product-service-service.yaml
│   ├── order-service.yaml
│   ├── order-service-service.yaml
│   ├── payment-service.yaml
│   ├── payment-service-service.yaml
│   ├── notification-service.yaml
│   ├── api-gateway.yaml
│   └── api-gateway-service.yaml
│
├── .gitignore
├── README.md
└── LICENSE
API Endpoints
Product Service
POST   /api/product
GET    /api/product/{id}
GET    /api/product
PUT    /api/product/{id}
DELETE /api/product/{id}

Through API Gateway:

http://localhost:8085/api/product/{id}
Order Service
POST /api/orders
GET  /api/orders/{id}

Through API Gateway:

http://localhost:8085/api/orders
Example Order Request
{
  "customerName": "John Doe",
  "items": [
    {
      "productId": 1,
      "quantity": 2
    }
  ]
}
Docker

Dockerfiles are provided for all application services.

Images:

product-service:1.0
order-service:1.0
payment-service:1.0
notification-service:1.0
api-gateway:1.0

Build an individual service image:

docker build -t product-service:1.0 ./product-service

The project also uses Docker for infrastructure such as Kafka and Redis.

Kubernetes

Basic Kubernetes manifests are provided under:

k8s/

The project demonstrates:

Namespace
Deployments
Services
ConfigMap
Secret
ClusterIP
NodePort
Container configuration

The API Gateway is exposed through a NodePort, while internal services use ClusterIP.

Running Locally

Start infrastructure:

MySQL
Kafka
Redis

Then start the services:

Product Service  -> 8080
Order Service    -> 8081
Payment Service  -> 8082
API Gateway      -> 8085
Notification     -> Kafka consumer
Design Decisions
Database per Service

Each microservice owns its data to maintain service independence.

REST for Product Validation

Order creation requires product information immediately, so REST is used for synchronous validation.

Kafka for Payment Processing

Payment processing is asynchronous and decoupled from order creation.

Redis for Product Reads

Product data is frequently read, making it suitable for caching.

No Shared Entities

Services communicate through APIs and events instead of sharing JPA entities.

