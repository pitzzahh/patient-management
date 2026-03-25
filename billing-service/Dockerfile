FROM maven:3.9.14-eclipse-temurin-21 AS build
LABEL authors="Peter John Arao"

WORKDIR /app

COPY pom.xml .

RUN mvn dependency:go-offline -B

COPY src ./src

RUN mvn clean package

FROM eclipse-temurin:21-jre-noble AS runtime

WORKDIR /app

COPY --from=build /app/target/*-SNAPSHOT.jar ./app.jar

EXPOSE 4001
EXPOSE 5001

ENTRYPOINT ["java", "-jar", "app.jar"]