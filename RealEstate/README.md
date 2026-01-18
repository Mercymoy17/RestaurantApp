# Real Estate Housing Application

A complete Spring Boot web application for real estate housing management with search functionality and tour request system.

## Features

### Public Features
- **House Search**: Search houses by location, state, zip code, price range, and bedrooms
- **House Listings**: View all available houses with status (Available/Pending/Sold)
- **House Details**: Detailed view of individual houses
- **Tour Requests**: Users can request tours by providing name, email, and phone number

### Admin Features
- **Admin Dashboard**: Overview of houses and tour requests
- **House Management**: Add, edit, update, and delete houses
- **Tour Request Management**: View all tour requests from users

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+

## Database Setup

1. Create MySQL database:
```sql
CREATE DATABASE housing_db;
```

2. Update database credentials in `src/main/resources/application.properties`:
```properties
spring.datasource.username=your_mysql_username
spring.datasource.password=your_mysql_password
```

## Running the Application

1. Build the project:
```bash
mvn clean install
```

2. Run the application:
```bash
mvn spring-boot:run
```

3. Access the application:
- **Main Website**: http://localhost:8080
- **Admin Login**: http://localhost:8080/login

## Default Admin Account
- **Username**: admin
- **Password**: admin123

## Application Structure

```
src/main/java/com/realestate/housing/
├── entity/          # JPA entities (House, TourRequest)
├── repository/      # Data access layer
├── service/         # Business logic layer
├── controller/      # Web controllers
├── config/          # Security configuration
└── HousingApplication.java

src/main/resources/
├── templates/       # Thymeleaf templates
└── application.properties
```

## Database Schema

### Houses Table
- id (Primary Key)
- price (Decimal)
- bedrooms (Integer)
- location (String)
- state (String)
- zip_code (String)
- status (Enum: AVAILABLE, PENDING, SOLD)
- description (Text)

### Tour Requests Table
- id (Primary Key)
- name (String)
- email (String)
- phone (String)
- house_id (Foreign Key)
- request_date (DateTime)
- status (Enum: PENDING, CONFIRMED, COMPLETED, CANCELLED)

## Usage

### For Users
1. Browse houses on the home page
2. Use search filters to find specific houses
3. Click "View Details" to see house information
4. Fill out the tour request form to schedule a visit
5. Receive confirmation after submitting the request

### For Admins
1. Login with admin credentials
2. Access the admin dashboard
3. Manage houses (add, edit, delete)
4. View tour requests from users
5. Update house status as needed

## Technologies Used

- **Backend**: Spring Boot 3.2.0
- **Database**: MySQL with JPA/Hibernate
- **Security**: Spring Security
- **Frontend**: Thymeleaf + Bootstrap 5
- **Build Tool**: Maven

## Future Enhancements

- Image upload for houses
- Email notifications for tour requests
- Advanced search filters
- User registration and authentication
- Payment integration
- Real-time notifications
- Mobile responsive improvements