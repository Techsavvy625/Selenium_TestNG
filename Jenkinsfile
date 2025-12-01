pipeline {
    agent any

    tools {
        jdk 'jdk17'
        maven 'maven3'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }
        stage('Build & Test') {
            steps {
                sh 'mvn -B clean test'
            }
        }
        stage('Archive Reports') {
            steps {
                junit '**/surefire-reports/*.xml'
                archiveArtifacts artifacts: 'reports/screenshots/**/*.png', allowEmptyArchive: true
            }
        }
    }
}

