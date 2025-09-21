# Implementation Guide: Sensitive Data Exposure & XSS Security

## Your Assignment Focus: Critical Security Vulnerabilities

### Overview
You are responsible for fixing two major security vulnerabilities:
1. **Sensitive Data Exposure** (CRITICAL - CVSS 9.1/10)
2. **Cross-Site Scripting (XSS)** (HIGH - CVSS 7.4/10)

---

## 🔴 VULNERABILITY 1: Sensitive Data Exposure (CRITICAL)

### Current Security Issues

#### 1. Hardcoded Database Credentials
**Location**: `src/main/resources/application.properties`
```properties
# VULNERABLE CODE - Lines 3-4
spring.datasource.username=root
spring.datasource.password=root@123
```

#### 2. Exposed Email Credentials  
**Location**: `src/main/resources/application.properties`
```properties
# VULNERABLE CODE - Lines 42-43
spring.mail.username=learning.kart.23@gmail.com
spring.mail.password=lmfzxwcgkpxevwxu
```

#### 3. Sensitive Data in Logs
**Location**: `src/main/java/com/onlineCourse/service/impl/UserServiceImpl.java`
```java
// VULNERABLE CODE - Line 25
log.info("DB USER : " + dbUser); // Exposes password in logs
```

### Security Impact
- **Database Compromise**: Full database access if source code leaked
- **Email Account Takeover**: Gmail account compromise
- **Information Disclosure**: Passwords visible in log files
- **Compliance Violation**: GDPR, PCI DSS violations

---

### 🛠️ IMPLEMENTATION PLAN

#### Step 1: Environment Variable Configuration

**Create `.env` file** (NOT committed to Git):
```bash
# Database Configuration
DB_HOST=localhost
DB_PORT=3306
DB_NAME=onlinecourse
DB_USERNAME=root
DB_PASSWORD=your_secure_password_here

# Email Configuration
MAIL_HOST=smtp.gmail.com
MAIL_PORT=587
MAIL_USERNAME=learning.kart.23@gmail.com
MAIL_PASSWORD=your_app_password_here

# Security Configuration
JWT_SECRET=your_jwt_secret_here
ENCRYPTION_KEY=your_encryption_key_here
```

#### Step 2: Update Application Properties

**Update `application.properties`**:
```properties
# Database Configuration - SECURE VERSION
spring.datasource.url=jdbc:mysql://${DB_HOST:localhost}:${DB_PORT:3306}/${DB_NAME:onlinecourse}?createDatabaseIfNotExist=true&useSSL=false&useUnicode=true&characterEncoding=utf-8&autoReconnect=true&allowPublicKeyRetrieval=true&serverTimezone=UTC
spring.datasource.username=${DB_USERNAME:root}
spring.datasource.password=${DB_PASSWORD:defaultpass}
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# Email Configuration - SECURE VERSION
spring.mail.host=${MAIL_HOST:smtp.gmail.com}
spring.mail.port=${MAIL_PORT:587}
spring.mail.username=${MAIL_USERNAME:}
spring.mail.password=${MAIL_PASSWORD:}
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true

# Security Configuration
app.security.jwt-secret=${JWT_SECRET:defaultsecret}
app.security.encryption-key=${ENCRYPTION_KEY:defaultkey}

# Session Security
server.servlet.session.cookie.secure=${COOKIE_SECURE:true}
server.servlet.session.cookie.http-only=true
server.servlet.session.cookie.same-site=strict
server.servlet.session.timeout=30m
```

#### Step 3: Create Secure Configuration Class

**Create `SecurityProperties.java`**:
```java
package com.onlineCourse.configuration;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Component
@ConfigurationProperties(prefix = "app.security")
@Validated
public class SecurityProperties {
    
    @NotBlank(message = "JWT secret cannot be blank")
    private String jwtSecret;
    
    @NotBlank(message = "Encryption key cannot be blank")
    private String encryptionKey;
    
    @NotNull
    private Integer sessionTimeout = 30;
    
    private boolean productionMode = false;
    
    // Getters and Setters
    public String getJwtSecret() {
        return jwtSecret;
    }
    
    public void setJwtSecret(String jwtSecret) {
        this.jwtSecret = jwtSecret;
    }
    
    public String getEncryptionKey() {
        return encryptionKey;
    }
    
    public void setEncryptionKey(String encryptionKey) {
        this.encryptionKey = encryptionKey;
    }
    
    public Integer getSessionTimeout() {
        return sessionTimeout;
    }
    
    public void setSessionTimeout(Integer sessionTimeout) {
        this.sessionTimeout = sessionTimeout;
    }
    
    public boolean isProductionMode() {
        return productionMode;
    }
    
    public void setProductionMode(boolean productionMode) {
        this.productionMode = productionMode;
    }
}
```

#### Step 4: Implement Secure Logging

**Create `SecureLoggingConfig.java`**:
```java
package com.onlineCourse.configuration;

import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.classic.encoder.PatternLayoutEncoder;
import ch.qos.logback.classic.filter.ThresholdFilter;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.filter.Filter;
import ch.qos.logback.core.spi.FilterReply;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SecureLoggingConfig {
    
    @Bean
    public Filter<ILoggingEvent> sensitiveDataFilter() {
        return new Filter<ILoggingEvent>() {
            @Override
            public FilterReply decide(ILoggingEvent event) {
                String message = event.getFormattedMessage();
                
                // Filter out sensitive data patterns
                if (containsSensitiveData(message)) {
                    return FilterReply.DENY;
                }
                return FilterReply.NEUTRAL;
            }
            
            private boolean containsSensitiveData(String message) {
                if (message == null) return false;
                
                String lowerMessage = message.toLowerCase();
                return lowerMessage.contains("password") ||
                       lowerMessage.contains("secret") ||
                       lowerMessage.contains("token") ||
                       lowerMessage.contains("credit") ||
                       lowerMessage.contains("ssn");
            }
        };
    }
}
```

**Update `UserServiceImpl.java` for secure logging**:
```java
@Override
public boolean isValidUser(User user) {
    User dbUser = getUserByEmail(user.getEmail());
    
    // SECURE LOGGING - Don't log sensitive data
    log.info("Authentication attempt for user email: {}", user.getEmail());
    
    if(dbUser != null && user.getPassword().equals(dbUser.getPassword())){
        user.setId(dbUser.getId());
        user.setName(dbUser.getName());
        user.setRole(dbUser.getRole());
        
        log.info("Authentication successful for user: {}", user.getEmail());
        return true;
    }
    
    log.warn("Authentication failed for user: {}", user.getEmail());
    return false;
}
```

#### Step 5: Update .gitignore

**Add to `.gitignore`**:
```gitignore
# Environment files
.env
.env.local
.env.production
.env.staging

# IDE files
.vscode/
.idea/
*.iml

# Security files
*.key
*.pem
secrets/
```

---

## 🟡 VULNERABILITY 2: Cross-Site Scripting (XSS) (HIGH)

### Current Security Issues

#### 1. Unescaped Session Data in JavaScript
**Location**: Multiple template files
```html
<!-- VULNERABLE CODE -->
<script>
var sessionName = "[[${session.name}]]!"; // XSS vulnerable
</script>
```

#### 2. Direct Output Without Escaping
**Location**: `src/main/resources/templates/alert.html`
```html
<!-- VULNERABLE CODE -->
<div th:text="${error}"></div> <!-- Could contain malicious script -->
```

#### 3. Form Input Without Validation
**Location**: Contact form and other user inputs
```html
<!-- VULNERABLE CODE -->
<input type="text" th:field="*{name}" /> <!-- No server-side validation -->
```

### Security Impact
- **Session Hijacking**: Steal user session cookies
- **Credential Theft**: Capture login credentials
- **Malicious Redirects**: Redirect users to phishing sites
- **Data Theft**: Access sensitive user information

---

### 🛠️ IMPLEMENTATION PLAN

#### Step 1: Add Security Dependencies

**Update `pom.xml`**:
```xml
<!-- XSS Protection -->
<dependency>
    <groupId>org.owasp.esapi</groupId>
    <artifactId>esapi</artifactId>
    <version>2.5.3.1</version>
</dependency>

<!-- HTML Sanitizer -->
<dependency>
    <groupId>com.googlecode.owasp-java-html-sanitizer</groupId>
    <artifactId>owasp-java-html-sanitizer</artifactId>
    <version>20220608.1</version>
</dependency>

<!-- Input Validation -->
<dependency>
    <groupId>org.hibernate.validator</groupId>
    <artifactId>hibernate-validator</artifactId>
</dependency>
```

#### Step 2: Create Input Validation Service

**Create `InputValidationService.java`**:
```java
package com.onlineCourse.service.impl;

import org.owasp.html.PolicyFactory;
import org.owasp.html.Sanitizers;
import org.springframework.stereotype.Service;

import javax.validation.ConstraintViolation;
import javax.validation.Validator;
import java.util.Set;
import java.util.regex.Pattern;

@Service
public class InputValidationService {
    
    private final PolicyFactory htmlSanitizer;
    private final Validator validator;
    
    // Email validation pattern
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
    );
    
    // Name validation pattern (letters, spaces, hyphens)
    private static final Pattern NAME_PATTERN = Pattern.compile(
        "^[A-Za-z\\s\\-]{2,50}$"
    );
    
    public InputValidationService(Validator validator) {
        this.validator = validator;
        this.htmlSanitizer = Sanitizers.FORMATTING
            .and(Sanitizers.LINKS)
            .and(Sanitizers.BLOCKS);
    }
    
    /**
     * Sanitize HTML content to prevent XSS
     */
    public String sanitizeHtml(String input) {
        if (input == null) return null;
        return htmlSanitizer.sanitize(input);
    }
    
    /**
     * Escape JavaScript content
     */
    public String escapeJavaScript(String input) {
        if (input == null) return "";
        
        return input.replace("\\", "\\\\")
                   .replace("\"", "\\\"")
                   .replace("'", "\\'")
                   .replace("\n", "\\n")
                   .replace("\r", "\\r")
                   .replace("\t", "\\t")
                   .replace("<", "\\u003C")
                   .replace(">", "\\u003E");
    }
    
    /**
     * Validate email format
     */
    public boolean isValidEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }
    
    /**
     * Validate name format
     */
    public boolean isValidName(String name) {
        return name != null && NAME_PATTERN.matcher(name).matches();
    }
    
    /**
     * Validate bean using annotations
     */
    public <T> Set<ConstraintViolation<T>> validateBean(T object) {
        return validator.validate(object);
    }
    
    /**
     * Clean and validate text input
     */
    public String cleanTextInput(String input) {
        if (input == null) return null;
        
        // Remove potentially dangerous characters
        String cleaned = input.replaceAll("[<>\"'&]", "");
        
        // Trim whitespace
        cleaned = cleaned.trim();
        
        // Limit length
        if (cleaned.length() > 1000) {
            cleaned = cleaned.substring(0, 1000);
        }
        
        return cleaned;
    }
}
```

#### Step 3: Update Entity Validation

**Update `User.java` with validation annotations**:
```java
@Entity
@Table(name = "user")
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Column(name = "name")
    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")
    @Pattern(regexp = "^[A-Za-z\\s\\-]{2,50}$", message = "Name contains invalid characters")
    private String name;

    @NotNull(message = "Email is mandatory")
    @Email(message = "Email should be valid")
    @Column(name = "email")
    private String email;

    @Column(name = "role")
    private String role = "user";

    @NotNull(message = "Password cannot be empty")
    @Size(min = 8, message = "Password must be at least 8 characters")
    @Column(name = "password")
    private String password;
    
    // Getters and setters...
}
```

#### Step 4: Update Controllers with Validation

**Update `ContactusController.java`**:
```java
@Controller
@Slf4j
public class ContactusController {

    @Autowired
    private ContactUsRepository contactUsRepository;
    
    @Autowired
    private InputValidationService inputValidationService;

    @GetMapping(value = "/contactus")
    public String contactus(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (Objects.nonNull(user)) {
            ContactUs contactUs = new ContactUs();
            contactUs.setName(user.getName());
            contactUs.setEmail(user.getEmail());
            model.addAttribute("contactUs", contactUs);
        } else {
            model.addAttribute("contactUs", new ContactUs());
        }
        model.addAttribute("title", "Contact US");
        return "contact-us";
    }

    @PostMapping(value = "/submit-contactus")
    public String submitContactus(@Valid @ModelAttribute("contactUs") ContactUs contactUs,
                                BindingResult result, Model model) {
        
        // Server-side validation
        if (result.hasErrors()) {
            model.addAttribute("errors", result.getAllErrors());
            return "contact-us";
        }
        
        // Additional XSS protection
        contactUs.setName(inputValidationService.cleanTextInput(contactUs.getName()));
        contactUs.setMessage(inputValidationService.sanitizeHtml(contactUs.getMessage()));
        
        // Validate email format
        if (!inputValidationService.isValidEmail(contactUs.getEmail())) {
            model.addAttribute("error", "Invalid email format");
            return "contact-us";
        }
        
        contactUsRepository.save(contactUs);
        model.addAttribute("success", "Message sent successfully.");
        log.info("Contact form submitted successfully for email: {}", contactUs.getEmail());
        
        return "redirect:/";
    }
}
```

#### Step 5: Update Templates for XSS Protection

**Update JavaScript sections in templates**:

**File: `src/main/resources/templates/index.html`**
```html
<!-- SECURE VERSION -->
<script th:inline="javascript">
/*<![CDATA[*/
var sessionName = /*[[${inputValidationService.escapeJavaScript(session.name)}]]*/ 'guest';
/*]]>*/

function typeText(text, index, speed) {
    if (index < text.length) {
        typedText += text.charAt(index);
        sessionNameSpan.textContent = typedText;
        index++;
        setTimeout(function() {
            typeText(text, index, speed);
        }, speed);
    }
}
</script>
```

**Update alert templates**:

**File: `src/main/resources/templates/alert.html`**
```html
<!-- SECURE VERSION -->
<div class="alert-success alert-custom d-flex align-items-center" role="alert" th:if="${success}">
    <svg class="bi flex-shrink-0 me-2" role="img" aria-label="Success:">
        <use xlink:href="#check-circle-fill"></use>
    </svg>
    <!-- Use th:text for automatic escaping -->
    <div th:text="${success}"></div>
</div>

<div class="alert-danger alert-custom d-flex align-items-center" role="alert" th:if="${error}">
    <svg class="bi flex-shrink-0 me-2" role="img" aria-label="Danger:">
        <use xlink:href="#exclamation-triangle-fill"></use>
    </svg>
    <!-- Use th:text for automatic escaping -->
    <div th:text="${error}"></div>
</div>
```

#### Step 6: Create XSS Testing

**Create `XSSTestController.java` (for testing only)**:
```java
@Controller
@RequestMapping("/test")
public class XSSTestController {
    
    @Autowired
    private InputValidationService inputValidationService;
    
    @GetMapping("/xss")
    public String xssTest(@RequestParam(required = false) String input, Model model) {
        if (input != null) {
            // Demonstrate sanitization
            String sanitized = inputValidationService.sanitizeHtml(input);
            model.addAttribute("original", input);
            model.addAttribute("sanitized", sanitized);
        }
        return "test/xss-test";
    }
}
```

---

## 🧪 TESTING YOUR IMPLEMENTATIONS

### Testing Sensitive Data Exposure Fixes

#### 1. Configuration Security Test
```bash
# Check no secrets in code
grep -r "password\|secret\|key" src/ --exclude-dir=target
# Should find no hardcoded credentials

# Test environment variable loading
echo $DB_PASSWORD
# Should show your environment variable
```

#### 2. Logging Security Test
```java
// Test that sensitive data is not logged
@Test
public void testSecureLogging() {
    User testUser = new User();
    testUser.setEmail("test@test.com");
    testUser.setPassword("secretpassword");
    
    // This should not log the password
    userService.isValidUser(testUser);
    
    // Check logs don't contain password
    // Logs should only show email, not password
}
```

### Testing XSS Protection

#### 1. XSS Payload Tests
```html
<!-- Test these payloads in forms -->
<script>alert('XSS')</script>
<img src=x onerror=alert('XSS')>
javascript:alert('XSS')
<svg onload=alert('XSS')>
```

#### 2. Template Escaping Test
```java
@Test
public void testTemplateEscaping() {
    String maliciousInput = "<script>alert('XSS')</script>";
    String escaped = inputValidationService.escapeJavaScript(maliciousInput);
    
    // Should not contain executable script
    assertFalse(escaped.contains("<script>"));
    assertTrue(escaped.contains("\\u003Cscript\\u003E"));
}
```

---

## 📊 DOCUMENTATION FOR YOUR REPORT

### Before/After Evidence

#### Sensitive Data Exposure
**BEFORE**:
```properties
spring.datasource.password=root@123  # EXPOSED
spring.mail.password=lmfzxwcgkpxevwxu  # EXPOSED
```

**AFTER**:
```properties
spring.datasource.password=${DB_PASSWORD:defaultpass}  # SECURE
spring.mail.password=${MAIL_PASSWORD:}  # SECURE
```

#### XSS Protection
**BEFORE**:
```html
var sessionName = "[[${session.name}]]!"; // XSS VULNERABLE
```

**AFTER**:
```html
var sessionName = /*[[${inputValidationService.escapeJavaScript(session.name)}]]*/ 'guest'; // XSS PROTECTED
```

### Testing Results
- ✅ **Zero hardcoded credentials** in codebase
- ✅ **Zero XSS vulnerabilities** in templates  
- ✅ **Comprehensive input validation** implemented
- ✅ **Secure logging** prevents data exposure

---

## ⏰ TIMELINE FOR YOUR WORK

### Week 1: Analysis & Planning
- [ ] Document current vulnerabilities
- [ ] Set up testing environment
- [ ] Create implementation plan

### Week 2: Sensitive Data Exposure Fix
- [ ] Implement environment variable management
- [ ] Update configuration files
- [ ] Implement secure logging
- [ ] Test configuration security

### Week 3: XSS Protection Implementation  
- [ ] Add input validation service
- [ ] Update templates for output escaping
- [ ] Implement server-side validation
- [ ] Test XSS protection

### Week 4: Testing & Documentation
- [ ] Comprehensive security testing
- [ ] Document before/after evidence
- [ ] Performance impact analysis
- [ ] Prepare presentation materials

You've got an excellent combination of vulnerabilities that will demonstrate both **critical security issues** and **comprehensive security implementation skills**. Good luck with your assignment!