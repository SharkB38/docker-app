# -------- STAGE 1: BUILD --------
FROM gradle:9.3.1-jdk21-corretto AS builder
WORKDIR /app

COPY build.gradle settings.gradle .
COPY gradle ./gradle
RUN gradle dependencies

COPY src ./src
RUN gradle build -x test

# -------- STAGE 2: RUNTIME --------
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=builder /app/build/libs/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
