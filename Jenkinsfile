
pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Compiling Java application'
                bat 'javac Main.java'
            }
        }

        stage('Test') {
            steps {
                echo 'Executing automated tests'
                bat 'java Main'
            }
        }

        stage('Run Application') {
            steps {
                bat 'java Main'
            }
        }
    }

    post {
        success {
            echo 'Java CI Pipeline completed successfully'
        }

        failure {
            echo 'Java CI Pipeline failed'
        }
    }
}
