# ---------- BUILD STAGE ----------
FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /workspace

# Copy pom files first for better Docker layer caching
COPY p11-masking-spring-boot-starter/pom.xml p11-masking-spring-boot-starter/pom.xml
COPY books-api-demo/pom.xml books-api-demo/pom.xml

# Copy source
COPY p11-masking-spring-boot-starter/src p11-masking-spring-boot-starter/src
COPY books-api-demo/src books-api-demo/src

# Build and install the starter into the container's local Maven repo, then build demo app
RUN mvn -f p11-masking-spring-boot-starter/pom.xml -DskipTests clean install && \
    mvn -f books-api-demo/pom.xml -DskipTests clean package

# ---------- RUNTIME STAGE ----------
FROM eclipse-temurin:21-jre
WORKDIR /app

# Copy the built jar (adjust name if different)
COPY --from=build /workspace/books-api-demo/target/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
