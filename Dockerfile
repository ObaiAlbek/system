# Stage 1: Build
FROM maven:3.9-eclipse-temurin-21-alpine AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
# Baut das Projekt und überspringt Tests für den Build-Speed (Tests laufen in CI/CD)
RUN mvn clean package -DskipTests

# Stage 2: Run (Kleines Image für Production)
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
# Kopiert das fertige jar file aus Stage 1
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]