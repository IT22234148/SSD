# 🚀 Quick Setup Guide - Learning Kart

## Required Software
- **Java 21** (OpenJDK or Oracle JDK)
- **MySQL 8.0+**
- **Git**

## Setup Steps

### 1. Install Prerequisites
```bash
# Download and install:
# - Java 21: https://adoptium.net/temurin/releases/?version=21
# - MySQL 8.0: https://dev.mysql.com/downloads/mysql/
# - Git: https://git-scm.com/download/win
```

### 2. Setup Database
```sql
mysql -u root -p
CREATE DATABASE IF NOT EXISTS onlinecourse;
EXIT;
```

### 3. Clone & Configure
```bash
git clone https://github.com/arehman1711/online-course.git
cd online-course
```

Edit `src/main/resources/application.properties`:
```properties
spring.datasource.username=root
spring.datasource.password=your_mysql_password
```

### 4. Run Application
```bash
# Windows
.\mvnw.cmd spring-boot:run

# Linux/Mac
./mvnw spring-boot:run
```

### 5. Access Application
Open browser: `http://localhost:8080`

## Default MySQL Password
If you set MySQL password as `root@123` during installation, no configuration change needed.

## Troubleshooting
- **Java version**: `java -version` (should show Java 21)
- **MySQL running**: `net start mysql80` (Windows)
- **Port conflict**: Change port in application.properties: `server.port=8081`

That's it! Your application should be running. 🎉
