FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline -q
COPY src ./src
RUN mvn clean package -DskipTests -q

FROM eclipse-temurin:21-jdk
RUN apt-get update && apt-get install -y --no-install-recommends unzip curl \
    && rm -rf /var/lib/apt/lists/*
RUN curl -fL https://download.eclipse.org/ee4j/glassfish/glassfish-7.0.21.zip -o /tmp/gf.zip \
    && unzip -q /tmp/gf.zip -d /opt \
    && rm /tmp/gf.zip \
    && chmod +x /opt/glassfish7/bin/asadmin
COPY --from=build /app/target/Dom-1.0-SNAPSHOT.war \
     /opt/glassfish7/glassfish/domains/domain1/autodeploy/
EXPOSE 8080
CMD ["/opt/glassfish7/bin/asadmin", "start-domain", "--verbose", "domain1"]
