FROM eclipse-temurin:21-jdk
ENV LANG=C.UTF-8
WORKDIR /app
COPY src/ src/
RUN javac -d out src/*.java
CMD ["java", "-cp", "out", "ConsoleCourse", "--auto"];
