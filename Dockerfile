FROM eclipse-temurin:latest
ADD target/PMS.jar PMS.jar
ENTRYPOINT ["java", "-jar", "/PMS.jar"]