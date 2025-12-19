# Java 7 Enterprise Batch Transaction Processing System

## Overview
A Java 7–based enterprise batch processing application that ingests large
transaction files, processes records concurrently, ensures ACID guarantees
using JDBC transactions, and generates audit reports for failed records.

## Features
- Batch file ingestion (CSV)
- Manual JDBC transaction management
- Multithreaded processing using ExecutorService
- Retry mechanism with failure isolation
- Thread-safe failure tracking
- Audit & summary report generation
- Log4j-based logging

## Tech Stack
- Java 7
- JDBC
- PostgreSQL
- Maven
- Log4j
- JUnit 4

## How to Run
1. Create database schema:
   - Run `databaseSchema/schema.sql` in your PostgreSQL database.
2. Update `src/main/resources/db.properties` with your DB credentials if needed.
3. Build: `mvn clean install`
4. Run:
   ```bash
   java -jar target/transaction-processor-1.0-SNAPSHOT.jar transactions.csv
   ```
