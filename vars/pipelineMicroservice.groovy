def call(Map config) {
    pipeline {
        agent any


        stages {
            stage('Build Maven') {
                when {
                    // Exécute uniquement si le sous-dossier a été modifié
                    changeset "${config.servicePath}/**"
                }
                steps {
                    // Appel du script vars/buildMaven.groovy
                    buildMaven(config.servicePath)
                }
            }

            stage('Build Docker') {
                when {
                    changeset "${config.servicePath}/**"
                }
                steps {
                    // Appel du script vars/buildDocker.groovy
                    buildDocker(config.servicePath, "terraform-studio/${config.serviceName}")
                }
            }

            stage('Tag and Push Docker Image') {
                when {
                    changeset "${config.servicePath}/**"
                }
                steps {
                    pushDockerImage(config.serviceName, 'v1', config.dockerCredentialsId)
                }
            }

            stage('Run Docker Compose Down') {
                when {
                    expression { config.runCompose }
                }
                steps {
                    runDockerCompose(
                        direction: 'down',
                        dockerComposeFile: config.get('dockerComposeFile', 'docker-compose.yml')
                    )
                }
            }

            stage('Run Docker Compose Up') {
                when {
                    expression { config.runCompose }
                }
                steps {
                    runDockerCompose(
                        direction: 'up',
                        dockerComposeFile: config.get('dockerComposeFile', 'docker-compose.yml')
                    )
                }
            }
        }
    }
}