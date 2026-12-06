# Use Java 17 runtime
FROM eclipse-temurin:21-jre

# Set working directory
WORKDIR /app

# Copy Spring Boot JAR file
COPY target/*.jar app.jar

# Expose application port
EXPOSE 8082

# Run Spring Boot application
ENTRYPOINT ["java", "-jar", "app.jar"]