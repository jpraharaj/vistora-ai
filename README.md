**Database Metadata Crawler – Java & Spring Boot**

A Java-based database crawler that connects to a MySQL database, extracts tables, columns, primary keys, foreign keys, and automatically generates Java model classes based on the schema.

**Features**

-Connects to MySQL using JDBC

-Extracts complete database metadata

-Provides REST API endpoints to fetch metadata

-Automatically generates Java model classes

-Configurable database connection

-Clean modular architecture

**Tech Stack**

-Java 17

-Spring Boot

-MySQL Database

-JDBC

-Maven

-Lombok

-MySQL Workbench

**Dependencies Used**

1.spring-boot-starter-web: Required for building REST APIs.

2.spring-boot-devtools: Auto-restart during development.

3.mysql-connector-j: JDBC driver required to connect with MySQL.

4.lombok: Reduces boilerplate code.

5.spring-boot-starter-test: Useful for writing test cases.

Project Structure

src/main/java/com/vistoraai/dbcrawler/

│

├── config/

│── DbConfig.java

│── DatabaseConnector.java

│

├── crawler/

│── DbCrawlerService.java

│── ModelGenerator.java

│

├── controller/

│── CrawlerController.java

│

├── generated/

│── (Auto-created Java model classes)

│

└── DbCrawlerApplication.java

**How to Run the Project**

**1️. Clone the repository** :
git clone https://github.com/jpraharaj/vistora-ai.git

**2️.Open in IntelliJ or Eclipse**

**3️.Configure database**

**Update dbconfig.json:**

{
  "host": "localhost",
  "port": 3306,
  "database": "crawler_db",
  "username": "root",
  "password": "your_password"
}

**4️.Run MySQL and create tables**

**5️.Run Spring Boot application**

Run DbCrawlerApplication.

**REST API Endpoints**

Endpoint	Description

/crawler/tables	Returns list of all tables

/crawler/columns/{table}	Returns column details

/crawler/metadata	Returns full schema metadata

/crawler/generate-models	Generates Java model files

**System Workflow**

1️.Load Config

Reads DB configuration from JSON.

2️.Connect to DB

Creates JDBC connection.

3️.Extract Metadata

Reads tables, columns, PKs, and FKs.

4️.Generate Model Classes

Creates .java model files dynamically.

**Example Output**

Tables:
["students", "courses", "student_course"]

Generated Models:

Students.java

Courses.java

Student_course.java

Author

Jayashree Praharaj

Thank you for visiting this repository!
