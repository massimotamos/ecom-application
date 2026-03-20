FROM eclipse-temurin:21-jdk
WORKDIR /app
COPY . .
RUN chmod +x mvnw && ./mvnw -pl user-service -am clean package -DskipTests
CMD ["java", "-jar", "/app/user-service/target/user-service-0.0.1-SNAPSHOT.jar"]
