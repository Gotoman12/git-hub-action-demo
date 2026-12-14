// Needs a Linux agent with JDK 21, Maven and Docker
pipeline {
    agent any
    stages {
        stage('Test')         { steps { sh 'mvn -B clean test' } }
        stage('Package')      { steps { sh 'mvn -B package -DskipTests' } }
        stage('Docker build') { steps { sh 'docker build -t calculator:${BUILD_NUMBER} .' } }
    }
    post {
        always  { junit allowEmptyResults: true, testResults: 'target/surefire-reports/*.xml' }
        success { archiveArtifacts artifacts: 'target/calculator.jar' }
    }
}
