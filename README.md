# Identity SCIM Provisioning Application

A Spring Boot-based Identity Provisioning application implementing SCIM (System for Cross-domain Identity Management) v2.0 specification for user management and provisioning.

## Overview

This application provides RESTful endpoints for managing user identities according to the SCIM 2.0 specification. It includes features for user creation, retrieval, and provisioning job management, built with Spring Boot, Spring Data JPA, and Thymeleaf.

## Features

- **SCIM v2.0 Compliance**: RESTful API endpoints following SCIM 2.0 specification (`/scim/v2/Users`)
- **User Management**: Create, retrieve, and manage user identities
- **Provisioning Jobs**: Track and manage user provisioning workflows
- **Multi-Database Support**: H2 (in-memory), MySQL, and PostgreSQL
- **Spring Boot**: Built on Spring Boot 4.0.1 with Java 17+

## Run Identity SCIM Provisioning locally

Identity SCIM Provisioning is a [Spring Boot](https://spring.io/guides/gs/spring-boot) application built using [Maven](https://spring.io/guides/gs/maven/) or [Gradle](https://spring.io/guides/gs/gradle/).
Java 17 or later is required for the build, and the application can run with Java 17 or newer.

### Prerequisites

- Java 17 or newer (full JDK, not a JRE)
- [Git command line tool](https://help.github.com/articles/set-up-git)
- Maven or Gradle (wrapper scripts included)
- Docker (optional, for MySQL/PostgreSQL)

### Getting Started

1. Clone the repository:

```bash
git clone https://github.com/rajput-rana/identity-scim-provisioning.git
cd identity-scim-provisioning
```

2. Start the application:

**Using Maven:**
```bash
./mvnw spring-boot:run
```

**Using Gradle:**
```bash
./gradlew bootRun
```

3. Access the application:

- Web UI: <http://localhost:8080/>
- SCIM API: <http://localhost:8080/scim/v2/Users>
- H2 Console: <http://localhost:8080/h2-console>

## API Endpoints

### SCIM v2.0 User Endpoints

- `POST /scim/v2/Users` - Create a new user
- `GET /scim/v2/Users/{id}` - Retrieve a user by ID

### Example API Usage

**Create a User:**
```bash
curl -X POST http://localhost:8080/scim/v2/Users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "birthDate": "1990-01-01"
  }'
```

**Get a User:**
```bash
curl http://localhost:8080/scim/v2/Users/1
```

## Database Configuration

### Default Configuration (H2)

In its default configuration, Identity SCIM Provisioning uses an in-memory database (H2) which gets populated at startup with data. The H2 console is exposed at `http://localhost:8080/h2-console`, and it is possible to inspect the content of the database using the `jdbc:h2:mem:<uuid>` URL. The UUID is printed at startup to the console.

### MySQL Configuration

To use MySQL, set the active profile to `mysql`:

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=mysql
```

Start MySQL using Docker:
```bash
docker run -e MYSQL_USER=identity-provisioning \
  -e MYSQL_PASSWORD=identity-provisioning \
  -e MYSQL_ROOT_PASSWORD=root \
  -e MYSQL_DATABASE=identity-provisioning \
  -p 3306:3306 mysql:9.5
```

### PostgreSQL Configuration

To use PostgreSQL, set the active profile to `postgres`:

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=postgres
```

Start PostgreSQL using Docker:
```bash
docker run -e POSTGRES_USER=identity-provisioning \
  -e POSTGRES_PASSWORD=identity-provisioning \
  -e POSTGRES_DB=identity-provisioning \
  -p 5432:5432 postgres:18.1
```

### Using Docker Compose

You can also use the provided `docker-compose.yml` file to start the database containers:

```bash
# Start MySQL
docker compose up mysql

# Start PostgreSQL
docker compose up postgres
```

## Building a Container

You can build a container image using the Spring Boot build plugin:

```bash
./mvnw spring-boot:build-image
```

## Test Applications

At development time, you can use the test applications set up as `main()` methods:

- `IdentityProvisioningIntegrationTests` - Uses H2 database with Spring Boot Devtools
- `MySqlTestApplication` - MySQL integration tests using Testcontainers
- `PostgresIntegrationTests` - PostgreSQL tests using Docker Compose

These allow you to run the apps in your IDE for fast feedback and also run the same classes as integration tests against the respective database.

## Working with Identity SCIM Provisioning in your IDE

### IntelliJ IDEA

1. In the main menu, choose `File -> Open` and select the `pom.xml` file
2. CSS files are generated from the Maven build. Run `./mvnw generate-resources` or right-click on the project then `Maven -> Generates sources and Update Folders`
3. A run configuration named `IdentityProvisioningApplication` should be created automatically. Otherwise, run the application by right-clicking on the `IdentityProvisioningApplication` main class and choosing `Run 'IdentityProvisioningApplication'`

### Eclipse / Spring Tools Suite

1. Open the project via `File -> Import -> Maven -> Existing Maven project`, then select the root directory
2. Build on the command line `./mvnw generate-resources` or use the Eclipse launcher (right-click on project and `Run As -> Maven install`) to generate the CSS
3. Run the application's main method by right-clicking on `IdentityProvisioningApplication` and choosing `Run As -> Java Application`

### VS Code

1. Open the project folder in VS Code
2. Install the Java Extension Pack
3. Run the application using the Spring Boot Dashboard or by running `./mvnw spring-boot:run` in the terminal

## Project Structure

| Component | Location |
|-----------|----------|
| Main Application Class | [`IdentityProvisioningApplication.java`](src/main/java/com/rss/identity/IdentityProvisioningApplication.java) |
| SCIM User Controller | [`ScimUserController.java`](src/main/java/com/rss/identity/scim/ScimUserController.java) |
| Properties Files | [`application.properties`](src/main/resources/application.properties) |
| Database Schemas | [`src/main/resources/db/`](src/main/resources/db/) |
| Caching Configuration | [`CacheConfiguration.java`](src/main/java/com/rss/identity/system/CacheConfiguration.java) |

## Compiling the CSS

There is a `petclinic.css` in `src/main/resources/static/resources/css`. It was generated from the SCSS source files in `src/main/scss/`, combined with the [Bootstrap](https://getbootstrap.com/) library. If you make changes to the SCSS files or upgrade Bootstrap, you will need to re-compile the CSS resources using the Maven profile "css":

```bash
./mvnw package -P css
```

Note: There is no build profile for Gradle to compile the CSS.

## Technology Stack

- **Spring Boot** 4.0.1
- **Spring Data JPA** - Database access
- **Spring MVC** - Web framework
- **Thymeleaf** - Template engine
- **H2 / MySQL / PostgreSQL** - Database options
- **Maven / Gradle** - Build tools
- **Java 17+** - Programming language

## Contributing

Contributions are welcome! If you find a bug or have a suggestion for improvement, please:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

For bug reports and feature requests, please use the [GitHub Issues](https://github.com/rajput-rana/identity-scim-provisioning/issues) page.

## Author

**Rana Shaminder Singh**

- GitHub: [@rajput-rana](https://github.com/rajput-rana)

## License

This project is released under version 2.0 of the [Apache License](https://www.apache.org/licenses/LICENSE-2.0).

## Acknowledgments

This project is based on the Spring Identity Provisioning sample application and extends it with SCIM v2.0 compliance features.

