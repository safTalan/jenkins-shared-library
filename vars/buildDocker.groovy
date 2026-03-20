def call(String servicePath, String imageName) {
    echo "Construction de l'image Docker : ${imageName}"
    dir("${servicePath}") {
        sh "docker build -t ${imageName}:latest ."
    }
}
