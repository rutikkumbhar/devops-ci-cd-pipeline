
pipeline {
    agent any

    tools {
        jdk 'JDK17'
        maven 'Maven3'
    }

    environment {
        APP_NAME = 'student-feedback-portal'
        WAR_FILE = 'target/student-feedback-portal.war'
        HEALTH_URL = 'http://localhost:8081/student-feedback-portal/health'
        MAVEN_OPTS = '-Xms64m -Xmx192m'
    }

    options {
        skipDefaultCheckout(true)
        disableConcurrentBuilds()
        timestamps()
        timeout(time: 20, unit: 'MINUTES')
        buildDiscarder(logRotator(
            numToKeepStr: '10',
            artifactNumToKeepStr: '5'
        ))
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking out source code from GitHub...'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Compiling Java application...'
                sh 'mvn -B clean compile'
            }
        }

        stage('Test') {
            steps {
                echo 'Executing JUnit automated tests...'
                sh 'mvn -B test -DargLine=-Xmx128m'
            }

            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('Package') {
            steps {
                echo 'Generating WAR artifact...'
                sh 'mvn -B package -DskipTests'
                sh 'ls -lh "$WAR_FILE"'
            }
        }

        stage('Archive') {
            steps {
                echo 'Archiving WAR artifact...'
                archiveArtifacts(
                    artifacts: 'target/student-feedback-portal.war',
                    fingerprint: true
                )
            }
        }

        stage('Deploy') {
            steps {
                echo 'Deploying application to Apache Tomcat...'

                sh '''
                    sudo -n -u tomcat /opt/devops/deploy.sh < "$WAR_FILE"
                '''

                echo 'WAR deployment command completed.'
            }
        }

        stage('Verify') {
            steps {
                echo 'Verifying application health...'

                sh '''
                    sleep 20

                    for attempt in $(seq 1 12)
                    do
                        echo "Health check attempt: $attempt"

                        if HTTP_CODE=$(curl -sS \
                            --connect-timeout 3 \
                            --max-time 5 \
                            -o health-response.json \
                            -w '%{http_code}' \
                            "$HEALTH_URL")
                        then
                            if [ "$HTTP_CODE" = "200" ] &&
                               grep -q '"status":"UP"' health-response.json
                            then
                                cat health-response.json
                                echo
                                echo "Application is healthy."
                                exit 0
                            fi
                        fi

                        sleep 5
                    done

                    echo "ERROR: Application health check failed."
                    exit 1
                '''
            }
        }
    }

    post {
        success {
            echo 'CI/CD Pipeline completed successfully.'
            echo 'Application deployed and health verified.'
        }

        failure {
            echo 'CI/CD Pipeline failed.'
            echo 'Check console output for troubleshooting.'
        }

        always {
            echo "Build Number: ${env.BUILD_NUMBER}"
            echo "Build Result: ${currentBuild.currentResult}"
        }
    }
}
