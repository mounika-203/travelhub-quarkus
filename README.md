# TravelHub – Quarkus Application

A Java backend application for trip management, built using Quarkus.

## Technology Stack

- Java 21
- Quarkus
- Maven
- REST APIs
- Hibernate ORM with Panache
- H2 Database
- Bruno for API testing

## Features

- Retrieve all trips
- Retrieve a trip by ID
- Create a trip
- Update a trip
- Delete a trip
- Database persistence using Hibernate ORM

## Run the Application

On Windows:

    .\mvnw.cmd quarkus:dev

Application URL:

    http://localhost:8080

## Trip API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/trips | Get all trips |
| GET | /api/trips/{id} | Get trip by ID |
| POST | /api/trips | Create trip |
| PUT | /api/trips/{id} | Update trip |
| DELETE | /api/trips/{id} | Delete trip |

## Database

H2 database with Quarkus Dev Services
and Hibernate ORM with Panache.