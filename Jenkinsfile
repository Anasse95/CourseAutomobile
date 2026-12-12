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
                sh 'java -cp out TestCourse'
                sh 'java -cp out ConsoleCourse --auto'
            }
        }
        stage('Image Docker') {
            steps {
                sh 'docker build -t course-automobile .'
            }
        }
        stage('Conteneur') {
            steps {
                sh 'docker rm -f course-automobile || true'
                sh 'docker run --name course-automobile course-automobile'
            }
        }
    }
}