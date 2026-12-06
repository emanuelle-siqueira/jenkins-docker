pipeline {
    agent any

    options {
        skipDefaultCheckout()
        disableConcurrentBuilds()
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build - Docker') {
            steps {
                sh '''
                    rm -rf build
                    mkdir -p build

                    docker compose \
                        -f docker-compose.build.yml \
                        run --rm \
                        --user "$(id -u):$(id -g)" build
                '''
            }
        }

        stage('Testes - Docker') {
            steps {
                sh '''
                    docker compose \
                        -f docker-compose.test.yml \
                        run --rm \
                        --user "$(id -u):$(id -g)" test
                '''
            }
        }
    }

    post {
        success {
            echo 'Pipeline executado com sucesso!'
        }

        failure {
            echo 'Falha durante a execucao do pipeline!'
        }

        always {
            echo 'Pipeline finalizado.'
        }
    }
}