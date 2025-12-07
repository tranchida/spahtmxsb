# spahtmxsb

Application Spring Boot avec HTMX et Thymeleaf.

## Technologies

- Java 21
- Spring Boot 4.0.0
- Thymeleaf
- HTMX
- Tailwind CSS
- Lombok
- Maven

## Prérequis

- JDK 21
- Maven 3.x

## Installation

```bash
mvn clean install
```

## Lancement

```bash
mvn spring-boot:run
```

L'application sera accessible sur `http://localhost:8080`

## Structure

- Controllers: `HomeController`
- Models: `User`
- Templates Thymeleaf: `src/main/resources/templates/`
- Resources statiques: `src/main/resources/static/`
