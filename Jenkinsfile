pipeline {
    agent any

    tools {
        maven 'maven_3_9_12'
    }

    stages {
        stage('Build Maven') {
            steps {
                checkout scmGit(
                    branches: [[name: '*/main']],
                    userRemoteConfigs: [[url: 'https://github.com/pabbanaveen/jenkins-docker-with-jenkins-file']]
                )

                sh 'mvn clean install'
            }
        }
        stage('Build docker image') {
            steps{
                script{
                    sh 'docker build -t pabbanaveen07/jenkins-docker-with-jenkins-file .'
                }
            }
        }

         stage('Login to DockerHub') {
            steps {
                withCredentials([
                    usernameColonPassword(
                        credentialsId: 'pabbanaveen07Jenkins',
                        variable: 'password'
                    )
                ]) {
                    sh 'docker login -u ${password%%:*} -p ${password#*:}'
                }
            }
        }
        stage('Push Docker Image') {
            steps {
                sh 'docker push pabbanaveen07/jenkins-docker-with-jenkins-file'
            }
        }
    }
}