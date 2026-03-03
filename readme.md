# Student Mark Application

A simple Jakarta web application that calculates student results based on entered marks. Built with Jakarta Servlets, JSP, and Maven. Designed for deployment on **GlassFish 8** with **JDK 25**.

## Features

- Input student name and mark (0–100)
- Displays result: **Failed**, **Passed**, or **Passed with Distinction** with appropriate color coding
- Validates input (non-empty name, numeric mark within range)
- Handles errors gracefully with user-friendly error page
- Logging of successful submissions

## Technologies Used

- **Java 21+** (JDK 21+)
- **Jakarta EE 10** (Servlet 6.0)
- **JSP** (for views)
- **Maven** (build tool)
- **GlassFish 8** (Jakarta EE 10 compatible server)

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/example/studentmarkapp/
│   │       ├── exceptions/
│   │       │   └── StudentMarkException.java
│   │       └── servlets/
│   │           └── HomeServlet.java
│   └── webapp/
│       ├── error.jsp
│       ├── index.jsp
│       └── result.jsp
pom.xml
```

## Prerequisites

- **JDK 21+** installed and `JAVA_HOME` set
- **Maven 3.9+** (optional, can use IDE integration)
- **NetBeans 28** (or any IDE) with JDK 25 support
- **GlassFish 8** server (download from [Eclipse GlassFish](https://glassfish.org/download))

## Setup and Installation

### 1. Clone the repository
```bash
git clone https://github.com/AubreyMapaile/StudentMarkApp.git
cd StudentMarkApp
```

### 2. Build with Maven
```bash
mvn clean package
```
This generates a WAR file in the `target/` directory (e.g., `studentmarkapp.war`).

### 3. Deploy to GlassFish
- **Using NetBeans:** Right-click project → **Run** (NetBeans will automatically deploy to the configured GlassFish server).
- **Using GlassFish Admin Console:**
    - Start GlassFish, open `http://localhost:4848`
    - Go to **Applications** → **Deploy**
    - Select the WAR file and deploy with context root `/student-mark-app` (or as desired).
- **Using `asadmin` command:**
  ```bash
  asadmin deploy --name studentmarkapp target/studentmarkapp.war
  ```

### 4. Access the application
Open your browser and go to:
```
http://localhost:8080/studentmarkapp/
```
(Adjust port and context root if changed.)

## Usage

1. Enter the student's name and mark (0–100).
2. Click **Submit**.
3. View the result page showing the name, mark, and outcome (with color).
4. Click **Submit Another** to go back and enter another student.

## Error Handling

The application handles the following errors:

- Empty student name → shows "Student Name cannot be empty"
- Invalid mark (non-numeric) → shows "Invalid number format for mark: ..."
- Mark out of range (0–100) → shows "Mark must be between 0 and 100."

All errors are logged with `SEVERE` level.

## Configuration

The `pom.xml` uses the following properties:

```xml
<properties>
    <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    <maven.compiler.target>25</maven.compiler.target>
    <maven.compiler.source>25</maven.compiler.source>
    <junit.version>5.11.0</junit.version>
</properties>
```


## License

This project is for educational purposes. Feel free to use and modify it.

---

**Author:** Aubrey Mapaile  
**Date:** March 2026