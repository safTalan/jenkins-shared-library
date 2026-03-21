def call(String servicePath) {
    echo "Exécution de Maven pour le service : ${servicePath}"

    // 1. On demande à Jenkins de charger l'outil Maven qu'on vient de configurer
    def mvnHome = tool name: 'Maven3', type: 'maven'

    dir("${servicePath}") {
        // 2. On utilise le chemin absolu vers l'exécutable Maven téléchargé par Jenkins
        sh "${mvnHome}/bin/mvn clean package -DskipTests"
    }
}