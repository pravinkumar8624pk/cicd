
pipeline {
    agent any

    options {
    disableConcurrentBuilds()
    }

    environment {
        APP_HOST = '65.2.123.131'
        APP_USER = 'deploy'
    }

    stages {
        stage('Build') {
            steps {
                sh 'mvn clean package'
            }
        }

        stage('Archive') {
            steps {
                archiveArtifacts artifacts: 'target/*.jar'
            }
        }

        stage('Deploy') {
            steps {
                sshagent(credentials: ['cd-server-ssh']) {
                    sh '''
                        JAR=$(find target -maxdepth 1 -name '*.jar' | head -n 1)
                        scp "$JAR" ${APP_USER}@${APP_HOST}:/opt/app/app.jar
                    '''
                }
            }
        }
    }

    post {
        success {
            echo 'CI/CD Pipeline Successfully Completed!'
        }
        failure {
            echo 'CI/CD Pipeline Failed!'
        }
    }
}

