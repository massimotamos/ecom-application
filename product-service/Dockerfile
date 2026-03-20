FROM eclipse-temurin:21-jdk
WORKDIR /app
COPY . .
RUN chmod +x mvnw && ./mvnw -pl product-service -am clean package -DskipTests
CMD ["java", "-jar", "/app/product-service/target/product-service-0.0.1-SNAPSHOT.jar"]
