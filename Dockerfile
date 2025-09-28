FROM maven:3.9.9-eclipse-temurin-17 AS build

WORKDIR /app

COPY pom.xml .
RUN mvn dependency:go-offline -B

COPY src ./src
RUN mvn clean package -DskipTests

FROM openjdk:17-jdk-slim AS final

WORKDIR /app
COPY --from=build /app/target/chat-sessions-svc*.jar app.jar
EXPOSE 8080
# "-Dspring.profiles.active=docker",
ENTRYPOINT ["java", "-Dspring.profiles.active=docker", "-jar", "app.jar"]
RUN rm -rf /app/src /app/.m2
