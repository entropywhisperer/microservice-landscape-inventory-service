FROM eclipse-temurin:21-jre
WORKDIR /app

# Copy the JAR that was built by agent
COPY target/*.jar app.jar

# Security: Run as non-root user
RUN addgroup -S spring && adduser -S spring -G spring
USER spring:spring

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]