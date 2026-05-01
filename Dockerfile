FROM eclipse-temurin:21-jdk-alpine

WORKDIR /app

COPY . ./

RUN chmod +x mvnw

RUN ./mvnw -B -DskipTests clean package

CMD ["sh", "-c", "java -jar -Dquarkus.http.host=0.0.0.0 -Dquarkus.http.port=${PORT} target/quarkus-app/quarkus-run.jar"]