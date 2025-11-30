# EDUCAWAYS Backend

A Spring Boot backend application for EDUCAWAYS, a reading motivation platform with support for both web and mobile clients.

## Features

### Core Features

- **User Management**
  - User registration and authentication
  - JWT-based authentication with refresh tokens
  - Profile management (name, email, avatar, age, interests)
  - Reading goals tracking (daily/weekly pages or minutes)

- **Book Catalog**
  - CRUD operations for books
  - Book search and filtering by genre
  - Admin-only book creation/deletion
  - Support for multiple genres per book

- **Progress Tracking**
  - Reading session tracking (date, pages, minutes, progress %)
  - User progress per book
  - Reading streaks calculation
  - Achievement system
  - Progress summaries and statistics

## Technology Stack

- **Framework**: Spring Boot 3.2.0
- **Java Version**: 17+
- **Database**: PostgreSQL (MySQL also supported)
- **ORM**: JPA/Hibernate
- **Security**: Spring Security with JWT
- **API Documentation**: Swagger/OpenAPI 3
- **Mapping**: MapStruct
- **Caching**: Caffeine
- **Build Tool**: Maven

## Project Structure

```
src/main/java/com/educaways/
├── config/          # Configuration classes
├── controller/      # REST controllers
├── dto/            # Data Transfer Objects
│   ├── request/    # Request DTOs
│   └── response/   # Response DTOs
├── exception/      # Exception handling
├── mapper/         # MapStruct mappers
├── model/          # Entity classes
├── repository/     # JPA repositories
├── security/       # Security configuration
└── service/        # Business logic services
```

## Setup Instructions

### Prerequisites

- Java 17 or higher
- Maven 3.6+
- PostgreSQL 12+ (or MySQL 8+)
- IDE (IntelliJ IDEA, Eclipse, or VS Code)

### Database Setup

1. Create a PostgreSQL database:
```sql
CREATE DATABASE educaways;
```

2. Update database credentials in `application.yml`:
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/educaways
    username: your_username
    password: your_password
```

### Running the Application

1. Clone the repository:
```bash
cd educaways-backend
```

2. Build the project:
```bash
mvn clean install
```

3. Run the application:
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080/api`

### Default Credentials

After running the application, the following test users are created:

**Admin User:**
- Email: `admin@educaways.com`
- Password: `admin123`

**Regular Users:**
- Email: `john.doe@example.com`
- Password: `password123`
- Email: `jane.smith@example.com`
- Password: `password123`

## API Documentation

Once the application is running, access the Swagger UI at:
- **Swagger UI**: http://localhost:8080/api/swagger-ui.html
- **API Docs**: http://localhost:8080/api/api-docs

## API Endpoints

### Authentication (`/auth`)
- `POST /auth/register` - Register a new user
- `POST /auth/login` - Login user
- `POST /auth/refresh` - Refresh access token
- `POST /auth/logout` - Logout user

### Users (`/users`)
- `GET /users/me` - Get current user profile
- `GET /users/{id}` - Get user by ID
- `PUT /users/me` - Update current user profile

### Books (`/books`)
- `GET /books` - Get all books (paginated)
- `GET /books/search` - Search books by query/genres
- `GET /books/{id}` - Get book by ID
- `POST /books` - Create book (Admin only)
- `PUT /books/{id}` - Update book (Admin only)
- `DELETE /books/{id}` - Delete book (Admin only)

### Progress (`/progress`)
- `POST /progress/sessions` - Create reading session
- `GET /progress/sessions` - Get user's reading sessions
- `GET /progress/summary` - Get progress summary
- `GET /progress/streak` - Get reading streak
- `GET /progress/books` - Get user's book progress
- `POST /progress/goals` - Create reading goal
- `GET /progress/goals` - Get user's reading goals
- `GET /progress/achievements` - Get user's achievements

## Security

- JWT-based authentication
- Role-based access control (ROLE_USER, ROLE_ADMIN)
- Password hashing with BCrypt
- Refresh token mechanism
- Protected endpoints require Bearer token in Authorization header

## Configuration

Key configuration properties in `application.yml`:

- **JWT Secret**: Change `jwt.secret` in production
- **Database**: Configure PostgreSQL/MySQL connection
- **Pagination**: Default page size: 20, Max: 100
- **Caching**: Caffeine cache with 10-minute expiration

## Testing

Run tests with:
```bash
mvn test
```

## Production Considerations

1. **Security**:
   - Change JWT secret to a strong random string
   - Use environment variables for sensitive data
   - Enable HTTPS
   - Configure CORS properly for your frontend domains

2. **Database**:
   - Use connection pooling
   - Set up database backups
   - Consider read replicas for scaling

3. **Performance**:
   - Tune JPA batch size
   - Configure cache eviction policies
   - Monitor query performance

4. **Monitoring**:
   - Add logging framework (Logback/Log4j2)
   - Integrate with monitoring tools (Prometheus, etc.)
   - Set up health checks

## License

This project is licensed under the Apache License 2.0.

## Support

For issues and questions, please contact the EDUCAWAYS team.

