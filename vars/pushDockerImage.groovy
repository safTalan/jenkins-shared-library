def call(String imageName, String imageTag, String credentialsId) {
    withCredentials([usernamePassword(credentialsId: credentialsId, passwordVariable: 'DOCKER_PASSWORD', usernameVariable: 'DOCKER_USERNAME')]) {
        sh "docker login -u ${DOCKER_USERNAME} -p ${DOCKER_PASSWORD}"
        try {
            def dockerhubRepo = "safsaf707"
            def imageNameWithRepo = "${dockerhubRepo}/${imageName}"
            echo "Tagging and pushing image ${imageNameWithRepo}:${imageTag}"
            sh "docker tag ${imageName}:latest ${imageNameWithRepo}:${imageTag}"
            sh "docker push ${imageNameWithRepo}:${imageTag}"
        } finally {
            echo "Logging out of Docker registry..."
            sh "docker logout"
        }
    }
}
