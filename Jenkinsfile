
pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                echo 'Downloading Java project from GitHub'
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
                echo 'Testing Java application'
                bat 'java Main'
            }
        }

        stage('Run Application') {
            steps {
                echo 'Running Java application'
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

        always {
            echo 'Pipeline execution completed'
        }
    }
}
