FROM eclipse-temurin:17-jdk

WORKDIR /app

COPY target/*.jar producer.jar

ENTRYPOINT ["java","-jar","producer.jar"]