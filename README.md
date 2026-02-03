# Event Management API

This is a simple Spring Boot REST API for managing events.
The application supports basic CRUD operations like creating,
viewing, updating, and deleting events.

This project was built as part of a learning assignment to
understand how RESTful APIs work using Spring Boot.

## Features
- Create an event
- Get all events
- Get event by id
- Update an event
- Delete an event

## Tech Stack
- Java
- Spring Boot
- REST APIs

## Data Storage
This application uses in-memory storage (Java List).
No external database is used.

## How to Run
1. Clone the repository
2. Open the project in IntelliJ IDEA
3. Run the main application class
4. The application runs on `http://localhost:8080`

## API Endpoints

- GET `/events`  
  Get all events

- GET `/events/{id}`  
  Get event by id

- POST `/events`  
  Create a new event

- PUT `/events/{id}`  
  Update an existing event

- DELETE `/events/{id}`  
  Delete an event


