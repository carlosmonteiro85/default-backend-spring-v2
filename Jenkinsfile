pipeline {
    agent any
    environment {
        DOCKER_HUB_AUTH = 'docker-hub-credentials'
        SSH_AUTH = 'oracle-ssh-key'
        DOCKER_IMAGE_API = "85devs/finanflow-api"
        DOCKER_TAG = "1.0.${BUILD_NUMBER}"
        ORACLE_SERVER_IP = "123.456.78.9" // Coloque seu IP
        ORACLE_USER = "<usuario servidor>"
        DEPLOY_PATH = "/home/ubuntu/composes/<pasta de deploy>"
    }

    stages {
        stage('Checkout projeto') {
            steps {
                deleteDir()
                checkout scm
            }
        }

        stage('Build Back-end projeto') {
            when { changeset "/**" }
            steps {
                script {
                    echo "Mudanças detectadas no Back. Iniciando build..."
                    dir('back') {
                        sh "docker build -t ${DOCKER_IMAGE_API}:${DOCKER_TAG} ."
                        sh "docker build -t ${DOCKER_IMAGE_API}:latest ."
                    }

                    echo "Enviando imagens para o Docker Hub..."
                    withDockerRegistry([credentialsId: DOCKER_HUB_AUTH, url: '']) {
                        sh "docker push ${DOCKER_IMAGE_API}:${DOCKER_TAG}"
                        sh "docker push ${DOCKER_IMAGE_API}:latest"
                    }

                    echo "Conectando na Oracle Cloud via SSH nativo para Deploy..."
                    withCredentials([sshUserPrivateKey(credentialsId: SSH_AUTH, keyFileVariable: 'SSH_KEY')]) {
                        sh """
                            ssh -i ${SSH_KEY} -o StrictHostKeyChecking=no ${ORACLE_USER}@${ORACLE_SERVER_IP} "
                                cd ${DEPLOY_PATH} &&
                                docker-compose pull backend &&
                                docker-compose up -d backend
                            "
                        """
                    }
                }
            }
        }
    }

    post {
        always {
            script {
                echo "Limpando o workspace e imagens locais..."
                sh "docker image prune -f"
            }
        }
        success {
            echo "Pipeline processado com sucesso!"
        }
        failure {
            echo "Ocorreu um erro no pipeline."
        }
    }
}