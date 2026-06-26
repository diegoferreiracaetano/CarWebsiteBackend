# CarWebsiteBackend

Project repository for JavaND Project 2, where students implement a Vehicles API using Java and Spring Boot that can communicate with separate location and pricing services.

## Project Checklist

- [x] Clone starter code
- [x] Keep original `P02-VehiclesAPI` structure
- [x] Create project root in `Documents/Projects/CarWebsiteBackend`
- [x] Add Eureka Server module on port `8761`
- [x] Convert Pricing Service to Spring Data REST microservice
- [x] Register Pricing Service with Eureka as `pricing-service`
- [x] Make Vehicles API discover Pricing Service through Eureka
- [x] Implement Vehicles API CRUD service methods
- [x] Implement Vehicles API CRUD controller methods
- [x] Add required Pricing Service test
- [x] Add required Vehicles API controller CRUD tests
- [x] Add Swagger/OpenAPI dependency and UI path
- [x] Build all applications successfully
- [x] Run services together and verify end-to-end behavior

## Instructions

Check each component to see its details and instructions. Note that all three applications
should be running at once for full operation. Further instructions are available in the classroom.

- [Eureka Server](eureka-server)
- [Vehicles API](vehicles-api/README.md)
- [Pricing Service](pricing-service/README.md)
- [Boogle Maps](boogle-maps/README.md)

## Dependencies

The project requires the Maven Wrapper included in each module, Spring Boot, and Java 21 or newer.
