# Distributed Job Processing System

## Overview

Distributed Job Processing System is a Spring Boot backend application that processes jobs asynchronously using Redis queues and worker consumers. The system supports multiple job types, retry mechanisms, and extensible job processing using Strategy and Factory design patterns.

A simple web dashboard is provided to create jobs and monitor their execution status.

---

## Features

* Create and manage jobs through REST APIs
* MySQL database integration using Spring Data JPA
* Redis-based job queue
* Asynchronous job processing
* Worker consumer for automatic job execution
* Retry mechanism for failed jobs
* Strategy Pattern for handling different job types
* Factory Pattern for dynamic job handler selection
* JUnit 5 unit testing
* Bootstrap-based dashboard UI

---

## Supported Job Types

* EMAIL
* SMS
* REPORT

---

## Technology Stack

* Java 21
* Spring Boot
* Spring Data JPA
* MySQL
* Redis (Memurai)
* Maven
* Bootstrap
* JUnit 5

---

## Architecture

User Interface
↓
Spring Boot REST API
↓
MySQL Database
↓
Redis Queue
↓
Worker Consumer
↓
Job Handlers
↓
SUCCESS / FAILED

---

## Design Patterns Used

### Strategy Pattern

Implemented separate handlers for each job type:

* EmailJobHandler
* SmsJobHandler
* ReportJobHandler

### Factory Pattern

JobHandlerFactory dynamically selects the appropriate handler based on the job type.

---

## Retry Mechanism

Failed jobs are automatically retried up to 3 times before being marked as FAILED.

Example:

Attempt 1 → FAILED

Attempt 2 → FAILED

Attempt 3 → SUCCESS

or

Attempt 3 → FAILED

Final Status → FAILED

---

## Dashboard

The application includes a simple dashboard for:

* Creating jobs
* Viewing job status
* Tracking retry count
* Monitoring processing progress

---

## API Endpoints

### Create Job

POST /jobs

Request:

{
"jobType": "EMAIL",
"payload": "Welcome Email"
}

### Get All Jobs

GET /jobs

### Get Job By Id

GET /jobs/{id}

---

## Running the Application

1. Start MySQL
2. Start Redis/Memurai
3. Run Spring Boot application
4. Open:

http://localhost:8080

---

## Learning Outcomes

This project demonstrates:

* Backend API development
* Database integration
* Asynchronous processing
* Queue-based architecture
* Design patterns
* Unit testing
* Full-stack integration with a simple UI

---

## Author

Rakesh
