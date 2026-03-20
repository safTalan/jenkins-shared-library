def call(String servicePath) {
    echo "Exécution de Maven pour le service : ${servicePath}"
    dir("${servicePath}") {
        sh "mvn clean package -DskipTests"
    }
}
