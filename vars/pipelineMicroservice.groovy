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
        }
    }
}
