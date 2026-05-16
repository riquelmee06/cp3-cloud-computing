FROM maven:3.9.6-eclipse-temurin-17 AS builder
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline
COPY . .
RUN mvn clean package -DskipTests

FROM eclipse-temurin:17-jre-jammy
WORKDIR /opt/dimdimapp

COPY --from=builder /app/target/*.jar app.jar

VOLUME /tmp

RUN groupadd -r dimdimgroup && useradd -r -g dimdimgroup dimdimuser
RUN chown -R dimdimuser:dimdimgroup /opt/dimdimapp
USER dimdimuser

ENV APP_PROFILE=production

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]