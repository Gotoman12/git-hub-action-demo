# Stage 1: Build the application
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

# Copy pom.xml first and download dependencies for better layer caching
COPY pom.xml .
RUN mvn -B dependency:go-offline

# Copy source code and build the JAR
COPY src ./src
RUN mvn -B clean package -DskipTests

# Stage 2: Create a lightweight runtime image
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# Copy the built JAR from the build stage
COPY --from=build /app/target/calculator.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
# to run the application, use the following command:
# docker build -t calculator-app .