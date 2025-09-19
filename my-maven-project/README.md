# My Maven Project

This project is a simple web application that includes a login page. It is built using Maven and follows a standard directory structure for Java web applications.

## Project Structure

```
my-maven-project
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── example
│   │   │           └── App.java
│   │   ├── resources
│   │   │   └── application.properties
│   │   └── webapp
│   │       ├── WEB-INF
│   │       │   └── web.xml
│   │       └── login.html
│   └── test
│       ├── java
│       │   └── com
│       │       └── example
│       │           └── AppTest.java
│       └── resources
│           └── test-application.properties
├── pom.xml
└── README.md
```

## Setup Instructions

1. **Clone the repository**:
   ```
   git clone <repository-url>
   ```

2. **Navigate to the project directory**:
   ```
   cd my-maven-project
   ```

3. **Build the project**:
   ```
   mvn clean install
   ```

4. **Run the application**:
   You can run the application using a servlet container like Apache Tomcat. Deploy the `webapp` directory to your server.

## Usage

- Open your web browser and navigate to `http://localhost:8080/login.html` to access the login page.
- Enter your credentials and submit the form.

## Testing

To run the unit tests, execute the following command:
```
mvn test
```

This will run all the tests defined in the `src/test` directory.

## Dependencies

This project uses Maven for dependency management. Please refer to the `pom.xml` file for the list of dependencies used in this project.