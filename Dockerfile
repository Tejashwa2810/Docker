FROM openjdk:17

WORKDIR /app

COPY target/dockerTest-0.0.1-SNAPSHOT.jar /app/dockerTest-0.0.1-SNAPSHOT.jar

EXPOSE 8080

ENTRYPOINT ["java","-jar","dockerTest-0.0.1-SNAPSHOT.jar"]
