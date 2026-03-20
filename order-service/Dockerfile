FROM eclipse-temurin:21-jdk
WORKDIR /app
COPY . .
RUN chmod +x mvnw && ./mvnw -pl order-service -am clean package -DskipTests
CMD ["java", "-jar", "/app/order-service/target/order-service-0.0.1-SNAPSHOT.jar"]
