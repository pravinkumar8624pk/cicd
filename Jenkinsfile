
pipeline {
    agent any

    stages {

        stage('Git Checkout') {
            steps {
                echo 'Downloading source code'
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                sh 'mvn test'
            }
        }

        stage('Package') {
            steps {
                sh 'mvn package'
            }
        }

        stage('Archive') {
            steps {
                archiveArtifacts artifacts: 'target/*.jar'
            }
        }
    }

    post {
        success {
            echo 'CI Pipeline Successfully Completed!'
        }

        failure {
            echo 'CI Pipeline Failed!'
        }
    }
}
