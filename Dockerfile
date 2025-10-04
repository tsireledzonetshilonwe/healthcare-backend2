FROM eclipse-temurin:21-jre
WORKDIR /app
COPY target/healthcare-1.0-SNAPSHOT.jar app.jar
EXPOSE 8080
ENV SPRING_PROFILES_ACTIVE=prod
ENTRYPOINT ["java", "-jar", "app.jar"]

