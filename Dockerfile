FROM amazoncorretto:25
WORKDIR /app
COPY ./target/welcome.jar /app
EXPOSE 8080
CMD ["java", "-jar", "welcome.jar"]