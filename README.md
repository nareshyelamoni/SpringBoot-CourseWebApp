# Spring Boot Course Web Application

## Project Overview

This project demonstrates how to develop a simple web application using Spring Boot, Spring MVC, Java Model classes, and JSP pages.

It explains how to pass individual attributes and complete Java objects from a Spring MVC Controller to JSP views using the Spring `Model` interface.

## Technologies Used

- Java
- Spring Boot
- Spring MVC
- JSP (JavaServer Pages)
- Maven
- HTML
- CSS

## Features

- Course information management.
- Spring MVC Controller implementation.
- Java Bean / Model class implementation.
- Passing individual attributes from Controller to JSP.
- Passing complete Java objects from Controller to JSP.
- JSP Expression Language (EL) for displaying data.

## Project Structure

```text
src/main/java/com/naresh/
    ├── controller/
    │   └── CourseController.java
    └── model/
        └── Course.java

src/main/webapp/view/
    ├── courseInfo.jsp
    └── courseDetail.jsp

src/main/resources/
    └── application.properties
```

## Application URLs

Base URL: `http://localhost:8484/SubbuTechTalkApp`

| Endpoint | Description |
|---|---|
| `/courseInfo` | Displays individual course attributes |
| `/courseDetails` | Displays course details using a Java object |

## Concepts Learned

1. Spring MVC architecture.
2. `@Controller` annotation.
3. `@GetMapping` annotation.
4. `Model` interface.
5. Java Bean classes.
6. Getters and setters.
7. JSP integration with Spring Boot.
8. JSP Expression Language.

## Author

**Naresh Yelamoni**

GitHub: [nareshyelamoni](https://github.com/nareshyelamoni)