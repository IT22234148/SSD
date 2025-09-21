package com.onlineCourse.configuration;

import com.onlineCourse.entities.Course;
import com.onlineCourse.service.interfaces.CourseService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private CourseService courseService;

    @Override
    public void run(String... args) throws Exception {
        log.info("Initializing sample course data...");
        
        // Check if courses already exist
        if (courseService.getCourseList(null).isEmpty()) {
            createSampleCourses();
            log.info("Sample courses created successfully!");
        } else {
            log.info("Courses already exist, skipping initialization.");
        }
    }

    private void createSampleCourses() {
        // Course 1: Java Programming
        Course javaCourse = new Course();
        javaCourse.setCourseName("Java Programming Fundamentals");
        javaCourse.setCourseDescription("Learn Java programming from basics to advanced concepts including OOP, collections, and frameworks.");
        javaCourse.setDuration(45);
        javaCourse.setPrice(1999);
        javaCourse.setTrainer("John Smith");
        javaCourse.setRating(4.5);
        courseService.save(javaCourse);

        // Course 2: Spring Boot
        Course springCourse = new Course();
        springCourse.setCourseName("Spring Boot Mastery");
        springCourse.setCourseDescription("Master Spring Boot framework for building enterprise-level web applications and microservices.");
        springCourse.setDuration(30);
        springCourse.setPrice(2499);
        springCourse.setTrainer("Sarah Johnson");
        springCourse.setRating(4.7);
        courseService.save(springCourse);

        // Course 3: Web Development
        Course webCourse = new Course();
        webCourse.setCourseName("Full Stack Web Development");
        webCourse.setCourseDescription("Complete web development course covering HTML, CSS, JavaScript, React, and Node.js technologies.");
        webCourse.setDuration(60);
        webCourse.setPrice(3499);
        webCourse.setTrainer("Mike Wilson");
        webCourse.setRating(4.6);
        courseService.save(webCourse);

        // Course 4: Python Programming
        Course pythonCourse = new Course();
        pythonCourse.setCourseName("Python for Data Science");
        pythonCourse.setCourseDescription("Learn Python programming with focus on data science, machine learning, and analytics applications.");
        pythonCourse.setDuration(40);
        pythonCourse.setPrice(1899);
        pythonCourse.setTrainer("Dr. Emily Chen");
        pythonCourse.setRating(4.8);
        courseService.save(pythonCourse);

        // Course 5: Database Management
        Course dbCourse = new Course();
        dbCourse.setCourseName("Database Design & Management");
        dbCourse.setCourseDescription("Master database concepts including SQL, MySQL, PostgreSQL, and database optimization techniques.");
        dbCourse.setDuration(25);
        dbCourse.setPrice(1599);
        dbCourse.setTrainer("Robert Davis");
        dbCourse.setRating(4.4);
        courseService.save(dbCourse);

        // Course 6: Free Course
        Course freeCourse = new Course();
        freeCourse.setCourseName("Introduction to Programming");
        freeCourse.setCourseDescription("A beginner-friendly introduction to programming concepts and basic coding principles.");
        freeCourse.setDuration(15);
        freeCourse.setPrice(0);  // Free course
        freeCourse.setTrainer("Lisa Anderson");
        freeCourse.setRating(4.2);
        courseService.save(freeCourse);

        log.info("Created 6 sample courses successfully!");
    }
}