pipeline {
    agent any

    environment {
        DOCKER_IMAGE = 'mayssa043/devops_app:latest'
        SONARQUBE_SERVER = 'sonarqube-server'
        NEXUS_URL = 'http://localhost:8081'
        NEXUS_REPO = 'tp-foyer'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build Application') {
            steps {
                script {
                    sh 'mvn clean package -DskipTests'
                    sh 'ls -l target/'
                }
            }
        }

        stage('Run Tests & JaCoCo Report') {
            steps {
                sh 'mvn test'
                sh 'mvn jacoco:report'
                jacoco(
                    execPattern: 'target/jacoco.exec',
                    classPattern: '**/target/classes',
                    sourcePattern: '**/src/main/java',
                    inclusionPattern: '**/*.class',
                    exclusionPattern: '**/generated-sources/**'
                )
            }
        }

        stage('Analyse SonarQube') {
            steps {
                script {
                    withSonarQubeEnv(SONARQUBE_SERVER) {
                        sh 'mvn sonar:sonar -Dsonar.projectKey=devops-spring-boot -Dsonar.host.url=http://localhost:9000'
                    }
                }
            }
        }

        stage('Docker Login & Build') {
            steps {
                script {
                    withCredentials([usernamePassword(credentialsId: 'docker-credentials', passwordVariable: 'DOCKER_PASSWORD', usernameVariable: 'DOCKER_USERNAME')]) {
                        sh 'echo "$DOCKER_PASSWORD" | docker login -u "$DOCKER_USERNAME" --password-stdin'
                    }
                    sh 'docker build -t $DOCKER_IMAGE .'
                }
            }
        }

        stage('Push Docker Image') {
            steps {
                script {
                    sh 'docker push $DOCKER_IMAGE'
                }
            }
        }

        stage('Deploy Artifact to Nexus') {
            steps {
                script {
                    withCredentials([usernamePassword(credentialsId: 'nexus-credential', passwordVariable: 'NEXUS_PASSWORD', usernameVariable: 'NEXUS_USERNAME')]) {
                        sh """
                            mvn deploy:deploy-file \
                                -Durl=$NEXUS_URL/repository/$NEXUS_REPO/ \
                                -DrepositoryId=deploymentRepo \
                                -Dfile=target/tp-foyer-0.0.1-SNAPSHOT.jar \
                                -DgroupId=tn.esprit \
                                -DartifactId=tp-foyer \
                                -Dversion=0.0.1-SNAPSHOT
                        """
                    }
                }
            }
        }

        stage('Clean Up') {
            steps {
                script {
                    sh 'docker image prune -f'
                }
            }
        }
    }
}
