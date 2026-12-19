FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
RUN --mount=type=cache,target=/root/.m2 mvn -B -ntp compile dependency:copy-dependencies -DincludeGroupIds=com.microsoft.playwright,com.google.code.gson,org.java-websocket,org.slf4j

FROM eclipse-temurin:21-jre-noble AS browser
ENV PLAYWRIGHT_BROWSERS_PATH=/ms-playwright
RUN --mount=type=bind,from=build,source=/app/target/dependency,target=/libs \
    java -cp '/libs/*' com.microsoft.playwright.CLI install --with-deps chromium --only-shell && \
    chmod -R a+rX /ms-playwright && apt-get clean

FROM build AS package
COPY src src
RUN --mount=type=cache,target=/root/.m2 mvn -B -ntp package -DskipTests

FROM browser
WORKDIR /app
COPY --from=package /app/target/feuerprobe-backend.jar app.jar
USER ubuntu
ENTRYPOINT ["java", "-jar", "app.jar"]
