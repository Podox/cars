FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY analytics-service/pom.xml analytics-service/
COPY analytics-service/src analytics-service/src
RUN mvn -f analytics-service/pom.xml clean package -DskipTests

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /app/analytics-service/target/*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
