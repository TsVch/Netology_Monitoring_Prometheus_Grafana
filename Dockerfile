# Этап сборки приложения
FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

# Этап запуска: в итоговый образ не попадает Maven
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/target/monitoring-demo-1.0.0.jar app.jar

# Ограничиваем максимальный размер Java Heap значением 768 МБ.
ENTRYPOINT ["java", "-Xms256m", "-Xmx768m", "-jar", "app.jar"]
