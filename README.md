# Kafka Redis Notification System

## Project Summary

This project is a microservices-based backend system built to
demonstrate event-driven architecture using Apache Kafka and performance
optimization using Redis caching.

It simulates a policy processing workflow where one service publishes
domain events and another service consumes and processes them
asynchronously.

The focus of this project is on: - Loose coupling between services -
Asynchronous communication - Distributed system design fundamentals -
Caching strategies - Containerized local setup

------------------------------------------------------------------------

## Architecture Overview

The system consists of two independent Spring Boot services:

1.  policy-service
    -   Exposes REST APIs
    -   Persists policy data
    -   Publishes domain events to Kafka
    -   Uses Redis for caching frequently accessed data
2.  notification-service
    -   Subscribes to Kafka topics
    -   Consumes policy events
    -   Processes notifications asynchronously

Infrastructure components: - Apache Kafka (Event Broker) - Zookeeper -
Redis (In-memory cache) - Docker Compose for orchestration

------------------------------------------------------------------------

## Event Flow

1.  Client sends a request to create a policy.
2.  policy-service validates and processes the request.
3.  Policy data is persisted.
4.  A Kafka event is published.
5.  notification-service consumes the event.
6.  Notification logic is executed.
7.  Redis cache is updated for optimized reads.

------------------------------------------------------------------------

## Tech Stack

-   Java 17
-   Spring Boot
-   Apache Kafka
-   Redis
-   Docker & Docker Compose
-   Maven
-   REST APIs
-   JUnit
-   Log4j

------------------------------------------------------------------------

## Key Engineering Concepts Demonstrated

-   Event-driven architecture
-   Producer--Consumer model using Kafka
-   Redis caching integration
-   Asynchronous processing
-   Microservices communication patterns
-   Input validation at API layer
-   Logging strategy using Log4j
-   Containerized infrastructure setup
-   Separation of concerns between services

------------------------------------------------------------------------

## Design Decisions

-   Kafka is used to decouple policy creation from notification
    handling.
-   Redis is used to reduce repeated database access for frequently
    queried policies.
-   Services are independently deployable.
-   Communication between services is event-based rather than
    synchronous REST calls.
-   Docker Compose is used to simulate distributed infrastructure
    locally.

------------------------------------------------------------------------

## How to Run the Project

### Step 1: Start Infrastructure

docker-compose up -d

Ensure Kafka, Zookeeper, and Redis are running.

### Step 2: Start policy-service

mvn clean install mvn spring-boot:run

### Step 3: Start notification-service

mvn clean install mvn spring-boot:run

------------------------------------------------------------------------

## Sample API

POST /policies

Sample Request:

{ "policyId": "P123", "policyHolderName": "John", "amount": 500000 }

Expected Behavior: - Policy is stored. - Kafka event is published. -
notification-service consumes the event. - Redis cache is updated.

------------------------------------------------------------------------

## Future Enhancements

-   Dead Letter Queue implementation
-   Retry mechanisms for failed consumers
-   API versioning
-   Centralized logging and monitoring
-   Circuit breaker integration
