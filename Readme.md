**Tech Stack**
- Java 17
- Spring Boot
- Spring Data JPA
- MySQL
- Docker & docker-compose

**Features**
- Venue management (add, list)
- Slot management per venue (no overlapping slots)
- Availability search by sport and time range
- Safe booking with concurrency protection
- Booking cancellation with immediate slot release
- Sports list fetched from public API (no hardcoding)

**Assumptions**
- 1 booking = 1 slot
- Slot time is immutable once booked
- Cancelled bookings free the slot immediately
- Single MySQL instance
- Sports must come from the public API only- https://stapubox.com/sportslist/
- REST APIs only (no UI)

**Slot Time Overlap Logic (Important)**
- When creating a slot, overlapping time ranges are not allowed.
- Two time ranges overlap if they share any common time.
- Overlap Condition Used
**existing.startTime < new.endTime
AND
existing.endTime   > new.startTime**
- This works because there for two intervals to not overlap, these cases are required
    1. [current_time_slot].....[new_time_slot]
    2. [new_time_slot]....[current_time_slot]
**APIs**
1. curl --location 'http://localhost:8080/venues'
2. curl --location 'http://localhost:8080/venues' \
   --header 'Content-Type: application/json' \
   --data '{
   "name": "Football Turf",
   "sportCode": "7061509"
   }
   '
3. curl --location 'http://localhost:8080/venues/1/slots' \
   --header 'Content-Type: application/json' \
   --data '{
   "startTime": "2026-01-09T06:00",
   "endTime": "2026-01-09T07:00"
   }'
4. curl --location 'http://localhost:8080/venues/available?sportCode=FOOTBALL&startTime=2026-01-09T06%3A00&endTime=2026-01-09T07%3A00'
5. curl --location 'http://localhost:8080/bookings' \
   --header 'Content-Type: application/json' \
   --data '{
   "slotId": "1"
   }'
6. curl --location --request PUT 'http://localhost:8080/bookings/1/cancel' \
   --data ''

**Dockerization Details**
- This project is fully dockerized using Docker and Docker Compose, allowing the entire application stack (backend + database) to be started with a single command.
- What Has Been Dockerized
  1. Spring Boot Application 
    --The application is built inside Docker using a multi-stage Docker build
    --No need to have Java or Maven installed locally
    --The final runtime image contains only the JRE, keeping it lightweight
  2. MySQL Database
    --Data is persisted using a Docker volume

Docker Files Used
- Dockerfile
- Uses a multi-stage build
- Stage 1: Builds the JAR using Maven
- Stage 2: Runs the application using a lightweight JRE
- docker-compose.yml
   --Starts both MySQL and the Spring Boot application 
   --Manages networking, environment variables, and volumes
   --Ensures MySQL starts before the application

How to Run the Application (Using Docker)
1. Prerequisites
- Docker
- Docker Compose
- Step 1: Clone the Repository
   git clone <repository-url>
   cd sports-booking
- Step 2: Start the Application
   docker-compose up --build
   This command will:
    - Build the Spring Boot application inside Docker
    - Start the MySQL container
    - Create the database (sports_booking) if it doesn’t exist
    - Start the Spring Boot application
    - Fetch and store sports data from the public API at startup
- Step 3: Verify the Application
   - Once startup is complete, the application will be available at:
   - http://localhost:8080
   - Example:  curl http://localhost:8080/venues

Stopping the Application
 - docker-compose down

Note
- This project focuses on correctness, simplicity, and safety rather than over-engineering.
  All core constraints from the assignment are respected.