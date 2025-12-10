FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY car-service/pom.xml car-service/
COPY car-service/src car-service/src
RUN mvn -f car-service/pom.xml clean package -DskipTests

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /app/car-service/target/*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
