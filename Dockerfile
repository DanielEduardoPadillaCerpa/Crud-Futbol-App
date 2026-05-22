FROM eclipse-temurin:24-jdk
COPY ./target/QUIZ--0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8113
ENTRYPOINT ["java", "-jar", "app.jar"]
