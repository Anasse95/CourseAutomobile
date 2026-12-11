ENV LANG=C.UTF-8
FROM eclipse-temurin:21-jdk
WORKDIR /app
COPY src/ src/
RUN javac -d out src/*.java
CMD ["java", "-cp", "out", "ConsoleCourse", "--auto"];
