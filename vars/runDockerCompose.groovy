def call(String direction = 'up') {
    echo "Running docker-compose ${direction}..."
    if (direction == 'down') {
        sh 'docker-compose down'
    } else {
        sh 'docker-compose up -d'
    }
}
