# 🎓 Learning Kart - Online Learning Platform

Learning Kart is a comprehensive web-based learning management system built with Spring Boot, MySQL, and Thymeleaf. This platform offers free courses for students with a modern, responsive interface that provides a user-friendly environment for students to sign up, log in, and enroll in courses.

## 🌟 Features

### For Students:

- **🔐 Sign Up and Login:** Students can create an account by signing up with their email. Once registered, they can log in securely to access the platform.
- **📚 Free Course Enrollment:** Students can browse through the list of available free courses and enroll in the ones they are interested in.
- **📖 Course Materials:** Access educational videos, downloadable PDFs, and other learning resources.
- **👤 Profile Management:** Update profiles with personal information, preferences, and profile pictures.
- **⭐ Feedback System:** Provide feedback and ratings to help improve course quality.

### For Admin:

- **📋 Course Management:** Add, edit, and delete courses with details like title, description, instructor information, and resources.
- **👥 User Management:** Manage user accounts, view profiles, and handle account-related issues.
- **📊 Course Analytics:** Track course performance, enrollment numbers, completion rates, and feedback.

## 🚀 Quick Start

### Prerequisites

- **Java 21** (OpenJDK or Oracle JDK)
- **MySQL 8.0+**
- **Maven 3.6+** (or use included wrapper)
- **Git**

### Installation Steps

1. **Clone the repository**
   ```bash
   git clone https://github.com/arehman1711/online-course.git
   cd online-course
   ```

2. **Set up MySQL Database**
   ```sql
   mysql -u root -p
   CREATE DATABASE IF NOT EXISTS onlinecourse;
   EXIT;
   ```

3. **Configure Database Connection**
   
   Update `src/main/resources/application.properties`:
   ```properties
   spring.datasource.username=root
   spring.datasource.password=root@123
   ```

4. **Run the Application**
   ```bash
   # Using Maven wrapper (recommended)
   ./mvnw spring-boot:run
   
   # For Windows
   .\mvnw.cmd spring-boot:run
   ```

5. **Access the Application**
   
   Open your browser and navigate to: `http://localhost:8080`

## 🛠 Technology Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 21 | Backend development |
| Spring Boot | 2.7.18 | Application framework |
| Spring Data JPA | 2.7.18 | Data persistence |
| Thymeleaf | 3.0.15 | Template engine |
| MySQL | 8.0+ | Database |
| Hibernate | 5.6.15 | ORM framework |
| Liquibase | 4.11.0 | Database migration |
| Lombok | 1.18.30 | Code generation |
| Bootstrap | 5.x | CSS framework |
| Maven | 3.8+ | Build tool |

## 📁 Project Structure

```
online-course/
├── src/
│   ├── main/
│   │   ├── java/com/onlineCourse/
│   │   │   ├── OnlineCourseApplication.java    # Main application class
│   │   │   ├── configuration/                  # Spring configuration
│   │   │   ├── controller/                     # Web controllers
│   │   │   ├── entities/                       # JPA entities
│   │   │   ├── repository/                     # Data repositories
│   │   │   ├── service/                        # Business logic
│   │   │   └── utils/                          # Utility classes
│   │   └── resources/
│   │       ├── application.properties          # App configuration
│   │       ├── db/changelog/                   # Database migrations
│   │       ├── static/                         # CSS, JS, images
│   │       └── templates/                      # Thymeleaf templates
│   └── test/                                   # Unit tests
├── file-repo/                                  # Course file storage
├── logs/                                       # Application logs
├── pom.xml                                     # Maven configuration
└── README.md                                   # This file
```

## 🔧 Configuration

### Complete Database Configuration

```properties
# Database Connection
spring.datasource.url=jdbc:mysql://localhost:3306/onlinecourse?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=root@123
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA/Hibernate Configuration
spring.jpa.generate-ddl=true
spring.jpa.hibernate.ddl-auto=update
spring.jpa.defer-datasource-initialization=false

# Liquibase (disabled for initial setup)
spring.liquibase.enabled=false

# File Repository
file.repo.enable=true
file.repo.path=file-repo/

# Email Configuration
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=learning.kart.23@gmail.com
spring.mail.password=your_app_password
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true

# Thymeleaf Configuration
spring.thymeleaf.cache=false
spring.thymeleaf.mode=HTML
spring.thymeleaf.encoding=UTF-8
```

## 🌐 Application Endpoints

### Main Pages
- `GET /` - Home page with course listings
- `GET /login` - User login page
- `GET /sign-up` - User registration page
- `GET /courses` - Browse all courses
- `GET /course/{id}` - View specific course details
- `GET /profile` - User profile management
- `GET /about` - About page
- `GET /contact-us` - Contact information

### Admin Functions
- `GET /admin` - Admin dashboard
- `POST /course/add` - Add new course
- `PUT /course/{id}` - Update existing course
- `DELETE /course/{id}` - Remove course

## 🔍 Troubleshooting

### Common Issues and Solutions

1. **"Name must be between 10 and 200 characters" Error**
   - This validation has been fixed to require minimum 2 characters
   - Restart the application after the fix

2. **Database Connection Failed**
   ```bash
   # Check if MySQL is running
   net start mysql80
   
   # Test connection
   mysql -u root -p"root@123" -e "SELECT VERSION();"
   ```

3. **Port 8080 Already in Use**
   ```properties
   # Add to application.properties
   server.port=8081
   ```

4. **Java Version Issues**
   ```bash
   # Verify Java 21 is installed
   java -version
   javac -version
   ```

5. **Maven Build Fails**
   ```bash
   # Clean and rebuild
   .\mvnw.cmd clean compile
   ```

## 💾 Database Schema

### Key Entities

**User Table**
- `id` (Primary Key, Auto-increment)
- `name` (VARCHAR, 2-200 characters)
- `email` (VARCHAR, Unique, Email validation)
- `password` (VARCHAR, Encrypted)
- `role` (VARCHAR, Default: 'user')

**Course Table**
- `id` (Primary Key, Auto-increment)
- `title` (VARCHAR)
- `description` (TEXT)
- `instructor` (VARCHAR)
- `price` (DECIMAL)
- `category` (VARCHAR)
- `created_date` (TIMESTAMP)
- `updated_date` (TIMESTAMP)

## 🧪 Testing

Run the application tests:

```bash
# Run all tests
.\mvnw.cmd test

# Run specific test
.\mvnw.cmd test -Dtest=UserServiceTest

# Build without tests
.\mvnw.cmd clean package -DskipTests
```

## 📦 Production Deployment

### Build JAR File
```bash
.\mvnw.cmd clean package
java -jar target/demo-0.0.1-SNAPSHOT.jar
```

### Docker Deployment
```dockerfile
FROM openjdk:21-jdk-slim
COPY target/demo-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app.jar"]
```

## 📱 Screenshots
## 📱 Screenshots

<img width="750" alt="Home Page" src="https://github.com/arehman1711/online-course/assets/115952882/c79405c7-c43c-4378-87f7-95b9a1355bda">
<img width="750" alt="Course Listing" src="https://github.com/arehman1711/online-course/assets/115952882/2c58ea25-3025-4594-9ecf-7af74601f836">
<img width="750" alt="Course Details" src="https://github.com/arehman1711/online-course/assets/115952882/6b22d8b2-2828-4b51-9bfd-7a1a0f414515">
<img width="750" alt="User Registration" src="https://github.com/arehman1711/online-course/assets/115952882/efcf6ce9-1fca-4554-b05c-f3dbbd54e4e4">
<img width="750" alt="User Login" src="https://github.com/arehman1711/online-course/assets/115952882/d1677550-cab4-4722-ba01-055f50f34cbc">
<img width="750" alt="Admin Dashboard" src="https://github.com/arehman1711/online-course/assets/115952882/33088db1-f08f-4fe0-ad81-74b4b5f01c93">
<img width="750" alt="Course Management" src="https://github.com/arehman1711/online-course/assets/115952882/4a27f7f1-6f87-4f0f-aa2b-d971080f7f02">
<img width="750" alt="Profile Management" src="https://github.com/arehman1711/online-course/assets/115952882/5cf8663a-ccba-4c26-8e03-4aa036e1cab0">
<img width="750" alt="Course Enrollment" src="https://github.com/arehman1711/online-course/assets/115952882/d4a9ed14-cc74-47c9-8a46-648d7f02fed9">
<img width="750" alt="Video Player" src="https://github.com/arehman1711/online-course/assets/115952882/299aaae8-de9c-49d3-a62d-006c09d3105b">
<img width="750" alt="Course Materials" src="https://github.com/arehman1711/online-course/assets/115952882/58769a2f-d851-4e07-83d7-d03359699cf0">
<img width="750" alt="Responsive Design" src="https://github.com/arehman1711/online-course/assets/115952882/f941183b-bb84-4fd8-910a-db0de69e2dc2">
<img width="750" alt="Mobile View" src="https://github.com/arehman1711/online-course/assets/115952882/7eb7a876-70d5-4837-953a-e5891422a258">

## 🤝 Contributing

We welcome contributions to Learning Kart! If you have suggestions, bug fixes, or want to add new features, please follow these steps:

1. **Fork** the Learning Kart repository
2. **Create** a new branch for your changes (`git checkout -b feature/amazing-feature`)
3. **Commit** your changes (`git commit -m 'Add some amazing feature'`)
4. **Push** to the branch (`git push origin feature/amazing-feature`)
5. **Submit** a pull request describing your changes for review

### Development Guidelines

- Follow Java coding conventions
- Write unit tests for new features
- Update documentation for API changes
- Use meaningful commit messages
- Ensure code passes existing tests

## 🔮 Future Enhancements

Learning Kart is an ongoing project with many opportunities for future improvements:

- 💳 **Paid Course Option:** Premium content with payment integration
- 💬 **Discussion Forum:** Student interaction and Q&A sections
- 🤖 **AI-Powered Recommendations:** Smart course suggestions based on user preferences
- 📱 **Mobile Application:** Native mobile apps for iOS and Android
- 🎥 **Live Streaming:** Real-time online classes and webinars
- 🏆 **Certification System:** Digital certificates upon course completion
- 🌍 **Multi-language Support:** Internationalization for global reach
- 📊 **Advanced Analytics:** Detailed learning progress tracking

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 📧 Contact & Support

- **Developer**: Abdul Rehman
- **GitHub**: [@arehman1711](https://github.com/arehman1711)
- **Email**: learning.kart.23@gmail.com
- **Issues**: [GitHub Issues](https://github.com/arehman1711/online-course/issues)

## 🙏 Acknowledgments

- Spring Boot team for the excellent framework
- MySQL for reliable database solution
- Thymeleaf for powerful templating engine
- Bootstrap for responsive design components
- Lombok for reducing boilerplate code
- All contributors and the open-source community

---

## 📊 Project Status

| Feature | Status |
|---------|--------|
| User Authentication | ✅ Complete |
| Course Management | ✅ Complete |
| File Upload & Management | ✅ Complete |
| Email Notifications | ✅ Complete |
| Responsive UI | ✅ Complete |
| Database Integration | ✅ Complete |
| Payment Integration | 🔄 Planned |
| Real-time Chat | 🔄 Planned |
| Mobile App | 🔄 Planned |

**Current Version**: 1.0.0  
**Last Updated**: September 2025  
**Build Status**: [![Build Status](https://img.shields.io/badge/build-passing-brightgreen)]()

---

*Your contributions can make Learning Kart an even better learning platform for students worldwide! 🌟*

