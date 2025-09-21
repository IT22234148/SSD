# SE4030 Secure Software Development - Assignment Plan

## Group Information
- **Group Size**: 4 members
- **Application**: Learning Kart Online Course Platform
- **Original Repository**: https://github.com/arehman1711/online-course
- **Assignment Repository**: [To be created after fixes]

## Vulnerability Distribution (2 per student + 1 OAuth)

### Student 1: Authentication & Authorization
1. **Plain Text Password Storage** (CRITICAL)
   - Current: Passwords stored in plain text
   - Fix: Implement BCrypt password hashing
   
2. **Weak Authentication System** (HIGH)
   - Current: Basic session-based auth without Spring Security
   - Fix: Implement Spring Security framework

### Student 2: Session & CSRF Security
1. **Missing CSRF Protection** (HIGH)
   - Current: All forms vulnerable to CSRF attacks
   - Fix: Implement CSRF tokens with Spring Security
   
2. **Insecure Session Management** (HIGH)
   - Current: Sessions without timeout, secure flags
   - Fix: Configure secure session management

### Student 3: [YOUR NAME] - Data Protection & XSS Security
1. **Sensitive Data Exposure** (CRITICAL)
   - Current: Credentials hardcoded in configuration
   - Fix: Environment variables and secure configuration
   
2. **Cross-Site Scripting (XSS)** (HIGH)
   - Current: Unescaped user input in templates
   - Fix: Implement proper input sanitization and output escaping

### Student 4: Input Validation & OAuth Implementation
1. **Logging Security Issues** (MEDIUM)
   - Current: Sensitive data logged in plain text
   - Fix: Implement secure logging practices
   
2. **OAuth/OpenID Connect Implementation**
   - Add Google OAuth login as alternative authentication method
   - Implement secure OAuth flow with proper token management

## Implementation Timeline

### Week 1: Vulnerability Analysis & Planning
- [ ] Complete security audit documentation
- [ ] Set up testing environment
- [ ] Create GitHub repository for fixed version
- [ ] Plan OAuth integration strategy

### Week 2: Core Security Fixes
- [ ] Implement password hashing (Student 1)
- [ ] Add Spring Security framework (Student 1)
- [ ] Implement CSRF protection (Student 2)
- [ ] Configure secure sessions (Student 2)

### Week 3: Data Protection & Validation
- [ ] Secure configuration management (Student 3)
- [ ] Implement secure logging (Student 3)
- [ ] Add input validation and XSS protection (Student 4)
- [ ] Begin OAuth implementation (Student 4)

### Week 4: OAuth Implementation & Testing
- [ ] Complete Google OAuth integration (Student 4)
- [ ] Comprehensive security testing
- [ ] Vulnerability verification and documentation
- [ ] Report writing

### Week 5: Documentation & Presentation
- [ ] Complete assignment report
- [ ] Create demonstration video (max 10 minutes)
- [ ] Prepare for viva presentation
- [ ] Final submission

## Testing Strategy

### Security Testing Tools
1. **OWASP ZAP** - Automated vulnerability scanning
2. **Burp Suite** - Manual penetration testing
3. **Maven Dependency Check** - Dependency vulnerability analysis
4. **SonarQube** - Static code analysis

### Test Cases
- [ ] Authentication bypass attempts
- [ ] CSRF attack simulation
- [ ] XSS payload injection
- [ ] Session hijacking tests
- [ ] OAuth flow security validation

## Deliverables Checklist

### 1. README.txt
- [ ] Group member names and index numbers
- [ ] Original GitHub repository link
- [ ] Modified repository link
- [ ] YouTube video link (max 10 minutes)

### 2. PDF Report Sections
- [ ] Executive Summary
- [ ] Application Overview
- [ ] Vulnerability Analysis (original state)
- [ ] Security Fixes Implementation
- [ ] OAuth/OpenID Connect Implementation
- [ ] Testing Results
- [ ] Lessons Learned & Best Practices
- [ ] Individual Contributions
- [ ] References

### 3. Video Content (2.5 min per student)
- [ ] Student 1: Password security and authentication fixes
- [ ] Student 2: CSRF and session security implementation
- [ ] Student 3: Data protection and configuration security
- [ ] Student 4: XSS protection and OAuth integration

## Expected Grade: Good (8-10)
- **Application Complexity**: ✅ Full-stack enterprise application
- **Vulnerability Identification**: ✅ 8 distinct security issues
- **Fix Implementation**: ✅ Comprehensive security remediation
- **OAuth Implementation**: ✅ Google OAuth integration planned
- **Discussion Quality**: ✅ Detailed analysis and best practices
- **Individual Contribution**: ✅ Clear responsibility distribution