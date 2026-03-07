FROM eclipse-temurin:17-jdk

EXPOSE 8080

COPY target/jenkins-docker-with-jenkins-file.war /jenkins-docker-with-jenkins-file.war

ENTRYPOINT ["java","-jar","/jenkins-docker-with-jenkins-file.war"]