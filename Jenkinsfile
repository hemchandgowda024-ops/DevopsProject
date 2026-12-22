
pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking out project source code'
            }
        }

        stage('Build') {
            steps {
                echo 'Building Maven project'
                bat 'mvn clean compile'
            }
        }

        stage('Unit Testing') {
            steps {
                echo 'Running JUnit tests'
                bat 'mvn test'
            }
        }

        stage('Package') {
            steps {
                echo 'Creating executable JAR'
                bat 'mvn package -DskipTests'
            }
        }

        stage('Docker Build') {
            steps {
                echo 'Building Docker image'
                bat 'docker build -t electricity-bill-calculator:latest .'
            }
        }
    }

    post {
        success {
            echo 'SUCCESS: Maven build, tests and Docker image completed!'
        }

        failure {
            echo 'FAILURE: Check Jenkins Console Output.'
        }
    }
}
