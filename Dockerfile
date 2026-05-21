#(Build)
FROM maven:3.8.5-openjdk-17 AS build
WORKDIR /app
COPY . .

#Compiles the project ignoring tests to be faster
RUN mvn clean package -DskipTests

# (Run)
FROM openjdk:17.0.1-jdk-slim
WORKDIR /app

# Copy .jar in the build
COPY --from=build /app/target/spring-product-0.0.1-SNAPSHOT.jar app.jar

# Server Port
EXPOSE 8080

#Start Application
ENTRYPOINT ["java", "-jar", "app.jar"]