# Property Management System - Spring Boot Backend

Complete REST API backend for Property Management System built with Spring Boot 3.2.0 and Java 17, connected to Supabase PostgreSQL database.

## Features

- ✅ Complete CRUD operations for all entities
- ✅ Pagination and search functionality
- ✅ Input validation with helpful error messages
- ✅ File upload for property documents and unit photos
- ✅ Dashboard statistics endpoint
- ✅ Swagger UI documentation
- ✅ CORS enabled for frontend (localhost:3000)
- ✅ Global exception handling
- ✅ Lease overlap validation

## Tech Stack

- **Java**: 17
- **Spring Boot**: 3.2.0
- **Database**: PostgreSQL (Supabase)
- **Build Tool**: Maven
- **API Docs**: Springdoc OpenAPI (Swagger)
- **ORM**: Spring Data JPA

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- Supabase PostgreSQL database (already provisioned)

## Quick Start

### 1. Configure Database

Update `src/main/resources/application.properties` with your Supabase credentials:

```properties
spring.datasource.url=jdbc:postgresql://aws-0-us-east-1.pooler.supabase.com:6543/postgres?user=postgres.YOUR_PROJECT&password=YOUR_PASSWORD
spring.datasource.username=postgres.YOUR_PROJECT
spring.datasource.password=YOUR_PASSWORD
```

Get your credentials from: **Supabase Dashboard → Project Settings → Database**

### 2. Build the Project

```bash
mvn clean install
```

### 3. Run the Application

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### 4. Access Swagger UI

Open your browser and navigate to:
```
http://localhost:8080/swagger-ui.html
```

## API Endpoints

Base URL: `http://localhost:8080/api`

### Owners
- `GET /api/owners` - Get all owners (with pagination & search)
- `GET /api/owners/{id}` - Get owner by ID
- `POST /api/owners` - Create new owner
- `PUT /api/owners/{id}` - Update owner
- `DELETE /api/owners/{id}` - Delete owner

### Properties
- `GET /api/properties` - Get all properties
- `POST /api/properties` - Create new property
- `GET /api/properties/{id}` - Get property by ID
- `PUT /api/properties/{id}` - Update property
- `DELETE /api/properties/{id}` - Delete property

### Units
- `GET /api/units` - Get all units
- `POST /api/units` - Create new unit
- `GET /api/units/{id}` - Get unit by ID
- `PUT /api/units/{id}` - Update unit
- `DELETE /api/units/{id}` - Delete unit

### Tenants
- `GET /api/tenants` - Get all tenants
- `POST /api/tenants` - Create new tenant
- `GET /api/tenants/{id}` - Get tenant by ID
- `PUT /api/tenants/{id}` - Update tenant
- `DELETE /api/tenants/{id}` - Delete tenant

### Leases
- `GET /api/leases` - Get all leases
- `POST /api/leases` - Create new lease
- `GET /api/leases/{id}` - Get lease by ID
- `PUT /api/leases/{id}` - Update lease
- `DELETE /api/leases/{id}` - Delete lease

### Payments
- `GET /api/payments` - Get all payments
- `POST /api/payments` - Create new payment
- `GET /api/payments/{id}` - Get payment by ID
- `PUT /api/payments/{id}` - Update payment
- `DELETE /api/payments/{id}` - Delete payment

### Maintenance Requests
- `GET /api/maintenance-requests` - Get all maintenance requests
- `POST /api/maintenance-requests` - Create new maintenance request
- `GET /api/maintenance-requests/{id}` - Get maintenance request by ID
- `PUT /api/maintenance-requests/{id}` - Update maintenance request
- `DELETE /api/maintenance-requests/{id}` - Delete maintenance request

### Dashboard
- `GET /api/dashboard/stats` - Get dashboard statistics

### File Uploads
- `POST /api/properties/{id}/documents` - Upload property document
- `POST /api/units/{id}/photos` - Upload unit photo
- `DELETE /api/files/{id}` - Delete file

## Query Parameters

All GET list endpoints support:
- `page` (default: 0) - Page number
- `size` (default: 10) - Page size
- `search` - Search term

Example:
```
GET /api/owners?page=0&size=20&search=john
```

## Example Requests

### Create Owner
```bash
curl -X POST http://localhost:8080/api/owners \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@example.com",
    "phoneNumber": "+1234567890",
    "address": "123 Main St"
  }'
```

### Create Property
```bash
curl -X POST http://localhost:8080/api/properties \
  -H "Content-Type: application/json" \
  -d '{
    "propertyName": "Sunset Apartments",
    "address": "456 Oak Ave",
    "ownerId": 1,
    "type": "Residential",
    "status": "Active"
  }'
```

### Upload File
```bash
curl -X POST http://localhost:8080/api/properties/1/documents \
  -F "file=@document.pdf" \
  -F "category=contract"
```

## Project Structure

```
src/main/java/com/property/management/
├── config/              # Configuration classes
│   ├── CorsConfig.java
│   └── SwaggerConfig.java
├── controller/          # REST controllers
├── dto/                 # Data Transfer Objects
├── entity/              # JPA entities
├── exception/           # Exception handling
├── mapper/              # DTO mappers
├── repository/          # JPA repositories
└── service/             # Business logic
```

## Entity Relationships

- Owner → has many → Properties
- Property → has many → Units
- Unit → has many → Tenants
- Tenant → has many → Leases
- Lease → has many → Payments
- Unit → has many → Maintenance Requests

## Validation

All request DTOs include validation:
- `@NotBlank` for required strings
- `@NotNull` for required fields
- `@Email` for email fields
- Custom business logic validation

## Error Responses

Standard error response format:
```json
{
  "status": 400,
  "message": "Error description",
  "timestamp": "2024-01-15T10:30:00"
}
```

Validation errors:
```json
{
  "status": 400,
  "errors": {
    "firstName": "First name is required",
    "email": "Email should be valid"
  },
  "timestamp": "2024-01-15T10:30:00"
}
```

## Database

The application automatically creates all necessary tables in your Supabase PostgreSQL database on first run:
- owners
- properties
- units
- tenants
- leases
- payments
- maintenance_requests
- file_documents

## File Storage

Files are stored locally in the `./uploads` directory. File metadata is saved in the database.

## CORS

CORS is enabled for `http://localhost:3000` to allow frontend integration.

## Troubleshooting

### Port Already in Use
Change the port in `application.properties`:
```properties
server.port=8081
```

### Database Connection Issues
1. Verify Supabase credentials are correct
2. Check your IP is whitelisted in Supabase
3. Ensure Supabase project is active

### Build Failures
```bash
mvn clean
mvn install
```

## Complete Implementation

- ✅ 63 Java source files
- ✅ 8 Entity classes
- ✅ 8 Repository interfaces
- ✅ 16 DTO classes
- ✅ 8 Mapper classes
- ✅ 9 Service classes
- ✅ 9 Controller classes
- ✅ 2 Configuration classes
- ✅ 2 Exception handling classes
- ✅ 34 REST API endpoints

## License

This project is provided as-is for educational and commercial use.
