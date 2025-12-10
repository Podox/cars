FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY rental-service/pom.xml rental-service/
COPY rental-service/src rental-service/src
RUN mvn -f rental-service/pom.xml clean package -DskipTests

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /app/rental-service/target/*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
