# Bibliothèque Partagée Jenkins pour Microservices

Cette bibliothèque partagée Jenkins fournit un ensemble de scripts Groovy pour standardiser et simplifier les pipelines CI/CD pour les microservices.

## Structure du Projet

```
jenkins-shared-library/
├── src/org/talan/cicd/      # Pour les classes Groovy orientées objet complexes
├── vars/                    # Contient les fonctions directement appelables par le Jenkinsfile
│   ├── buildMaven.groovy
│   ├── buildDocker.groovy
│   ├── pushDockerImage.groovy
│   ├── runDockerCompose.groovy
│   └── pipelineMicroservice.groovy
└── resources/               # Fichiers de configuration statiques (fichiers JSON, scripts bash)
```

## Scripts Disponibles

### `vars/buildMaven.groovy`

Compile le code source Java à l'aide de Maven.
**Fonction :** `call(String servicePath)`
- `servicePath` : Le chemin vers le répertoire du microservice.

### `vars/buildDocker.groovy`

Construit l'image Docker pour un microservice.
**Fonction :** `call(String servicePath, String imageName)`
- `servicePath` : Le chemin vers le répertoire du microservice.
- `imageName` : Le nom à donner à l'image Docker.

### `vars/pushDockerImage.groovy`

Gère de manière sécurisée la connexion, le tag, le push et la déconnexion d'une image Docker. Le nom du dépôt est construit en utilisant le préfixe `safsaf707/`.
**Fonction :** `call(String imageName, String imageTag, String credentialsId)`
- `imageName` : Le nom local de l'image Docker à pousser (sans le préfixe du dépôt).
- `imageTag` : Le tag à appliquer à l'image (ex: `v1`, `latest`).
- `credentialsId` : L'ID des credentials pour le registre Docker.

### `vars/runDockerCompose.groovy`

Exécute une commande `docker-compose`.
**Fonction :** `call(String direction)`
- `direction` : La commande à exécuter (`'up'` pour `up -d` ou `'down'`).

### `vars/pipelineMicroservice.groovy`

Orchestrateur principal du pipeline. Il appelle les autres scripts et gère les étapes.
**Fonction :** `call(Map config)`
- `config` : Une map de configuration contenant :
    - `servicePath` : Le chemin vers le répertoire du microservice (ex: `'.'`).
    - `serviceName` : Le nom du service, utilisé pour nommer l'image Docker.
    - `dockerCredentialsId` : L'ID des credentials pour le registre Docker.
    - `runCompose` : (Optionnel) Un booléen pour exécuter les étapes `docker-compose down` et `up`.
    - `dockerComposeFile` : (Optionnel) Le chemin vers le fichier `docker-compose.yml`.

## Exemple d'utilisation dans un `Jenkinsfile`

Pour utiliser cette bibliothèque, configurez-la dans Jenkins. Créez ensuite un `Jenkinsfile` à la racine de votre microservice.

**Exemple 1 : Build et Push simples**
```groovy
@Library('jenkins-shared-library') _

pipelineMicroservice([
    servicePath: '.',
    serviceName: 'mon-super-service',
    dockerCredentialsId: 'safsafDocker'
])
```

**Exemple 2 : Redéploiement complet avec Docker Compose**
```groovy
@Library('jenkins-shared-library') _

// Exécute le build, le push, puis redémarre les services
pipelineMicroservice([
    servicePath: '/service/path',
    serviceName: 'mon-super-service',
    dockerCredentialsId: 'safsafDocker',
    runCompose: true,
    dockerComposeFile: './docker-compose.yml'
])
```

