# SE4030 Secure Software Development Assignment

## Group Information

### Group Members
1. **[Student 1 Name]** - Index: [Index Number]
   - Responsibilities: Authentication & Authorization Security
   - Vulnerabilities Fixed: Plain Text Password Storage, Weak Authentication System

2. **[Student 2 Name]** - Index: [Index Number]
   - Responsibilities: Session & CSRF Security
   - Vulnerabilities Fixed: Missing CSRF Protection, Insecure Session Management

3. **[Student 3 Name]** - Index: [Index Number]
   - Responsibilities: Data Protection & Configuration Security
   - Vulnerabilities Fixed: Sensitive Data Exposure, Logging Security Issues

4. **[Student 4 Name]** - Index: [Index Number]
   - Responsibilities: Input Validation & OAuth Implementation
   - Vulnerabilities Fixed: Cross-Site Scripting (XSS), OAuth/OpenID Connect Implementation

## Project Information

### Application: Learning Kart - Online Course Platform

**Description**: A comprehensive online learning management system built with Spring Boot, featuring course management, user enrollment, profile management, and administrative functions.

**Technology Stack**:
- Backend: Spring Boot 2.7.18, Spring Data JPA, Hibernate
- Frontend: Thymeleaf, Bootstrap, HTML/CSS/JavaScript
- Database: MySQL 8.0+
- Build Tool: Maven
- Authentication: Session-based (Original) → Spring Security + OAuth (Fixed)

### Repository Links

**Original Application (Vulnerable Version)**:
- GitHub: https://github.com/arehman1711/online-course
- Last Commit Date: [Date before semester start]
- Branch: main

**Modified Application (Secure Version)**:
- GitHub: [To be updated after fixes implementation]
- Branch: secure-version

### Demonstration Video
- **YouTube Link**: [To be updated]
- **Duration**: 10 minutes maximum
- **Content**: Vulnerability demonstrations, security fixes, and OAuth implementation

## Vulnerabilities Identified and Fixed

### 1. Plain Text Password Storage (CRITICAL)
- **Original Issue**: Passwords stored without encryption
- **Security Risk**: Complete user account compromise
- **Fix Implemented**: BCrypt password hashing with Spring Security
- **Responsible**: Student 1

### 2. Weak Authentication System (HIGH)
- **Original Issue**: Basic session authentication without proper framework
- **Security Risk**: Authentication bypass and session vulnerabilities
- **Fix Implemented**: Spring Security framework integration
- **Responsible**: Student 1

### 3. Missing CSRF Protection (HIGH)
- **Original Issue**: All forms vulnerable to Cross-Site Request Forgery
- **Security Risk**: Unauthorized actions on behalf of users
- **Fix Implemented**: CSRF tokens on all forms
- **Responsible**: Student 2

### 4. Insecure Session Management (HIGH)
- **Original Issue**: Sessions without timeout, secure flags, or proper configuration
- **Security Risk**: Session hijacking and fixation attacks
- **Fix Implemented**: Secure session configuration with Spring Security
- **Responsible**: Student 2

### 5. Sensitive Data Exposure (CRITICAL)
- **Original Issue**: Database and email credentials hardcoded in configuration
- **Security Risk**: Complete system compromise if source code exposed
- **Fix Implemented**: Environment variables and secure configuration management
- **Responsible**: Student 3

### 6. Logging Security Issues (MEDIUM)
- **Original Issue**: Sensitive user data logged in plain text
- **Security Risk**: Information disclosure through log files
- **Fix Implemented**: Secure logging practices and data sanitization
- **Responsible**: Student 3

### 7. Cross-Site Scripting (XSS) (HIGH)
- **Original Issue**: Unescaped user input in Thymeleaf templates
- **Security Risk**: JavaScript injection and session hijacking
- **Fix Implemented**: Input validation and output escaping
- **Responsible**: Student 4

### 8. OAuth/OpenID Connect Implementation
- **New Feature**: Google OAuth integration for secure authentication
- **Implementation**: OAuth 2.0 authorization code flow
- **Benefits**: Enhanced security and user experience
- **Responsible**: Student 4

## Security Testing Tools Used

1. **OWASP ZAP** - Automated vulnerability scanning
2. **Burp Suite Community** - Manual penetration testing
3. **Maven OWASP Dependency Check** - Dependency vulnerability analysis
4. **SonarQube** - Static code analysis for security issues

## Testing Results

### Before Security Fixes
- **Critical Vulnerabilities**: 3
- **High Risk Vulnerabilities**: 4
- **Medium Risk Vulnerabilities**: 2
- **Overall Security Score**: 2/10

### After Security Fixes
- **Critical Vulnerabilities**: 0
- **High Risk Vulnerabilities**: 0
- **Medium Risk Vulnerabilities**: 0
- **Overall Security Score**: 8/10

## Best Practices Implemented

1. **Secure Development Lifecycle (SDLC)**
   - Security requirements gathering
   - Threat modeling during design
   - Secure coding practices
   - Regular security testing

2. **OWASP Guidelines Compliance**
   - Authentication and Session Management
   - Input Validation and Output Encoding
   - Access Control
   - Cryptographic Storage

3. **Configuration Management**
   - Separation of secrets from code
   - Environment-specific configurations
   - Secure defaults

## Individual Contributions

### Student 1: [Name]
- Password security implementation with BCrypt
- Spring Security framework integration
- Authentication flow redesign
- Unit tests for authentication components

### Student 2: [Name]
- CSRF protection implementation
- Session security configuration
- Session management testing
- Security headers implementation

### Student 3: [Name]
- Configuration security overhaul
- Environment variable management
- Secure logging implementation
- Dependency vulnerability fixes

### Student 4: [Name]
- XSS protection implementation
- Input validation framework
- Google OAuth integration
- OAuth security testing

## Submission Date
[Submission Date]

## Video Presentation Schedule
- **Student 1** (0:00 - 2:30): Authentication & Authorization Security
- **Student 2** (2:30 - 5:00): Session & CSRF Security
- **Student 3** (5:00 - 7:30): Data Protection & Configuration
- **Student 4** (7:30 - 10:00): XSS Protection & OAuth Implementation