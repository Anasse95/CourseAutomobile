pipeline {
    agent any

    triggers {
        pollSCM('H/5 * * * *')
    }

    stages {
        stage('Compilation') {
            steps {
                sh 'javac -d out src/*.java'
            }
        }
        stage('Tests') {
            steps {
                sh 'java -cp out Main'
            }
        }
    }
}
