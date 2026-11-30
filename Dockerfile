# 1-кезең: WAR жинау
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /build
COPY pom.xml .
RUN mvn -q -B dependency:go-offline
COPY src ./src
RUN mvn -q -B package

# 2-кезең: Tomcat 10.1 + Redisson сессия менеджері
FROM tomcat:10.1-jdk17-temurin
ARG REDISSON_VERSION=3.40.2
ADD https://repo1.maven.org/maven2/org/redisson/redisson-all/${REDISSON_VERSION}/redisson-all-${REDISSON_VERSION}.jar /usr/local/tomcat/lib/
ADD https://repo1.maven.org/maven2/org/redisson/redisson-tomcat-10/${REDISSON_VERSION}/redisson-tomcat-10-${REDISSON_VERSION}.jar /usr/local/tomcat/lib/
RUN mkdir -p /usr/local/tomcat/conf/Catalina/localhost
COPY docker/ROOT.xml /usr/local/tomcat/conf/Catalina/localhost/ROOT.xml
COPY docker/redisson.conf /usr/local/tomcat/conf/redisson.conf
COPY --from=build /build/target/cart-cluster.war /usr/local/tomcat/webapps/ROOT.war
EXPOSE 8080
