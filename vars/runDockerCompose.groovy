def call(Map params) {
    def direction = params.get('direction', 'up')
    def dockerComposeFile = params.get('dockerComposeFile', 'docker-compose.yml')

    echo "Using docker-compose file: ${dockerComposeFile}"
    echo "Running docker-compose ${direction}..."

    if (direction == 'down') {
        sh "docker-compose -f ${dockerComposeFile} down"
    } else {
        sh "docker-compose -f ${dockerComposeFile} up -d"
    }
}
