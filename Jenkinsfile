// Builds the image (the Dockerfile runs the tests) and pushes it to the homelab registry.
pipeline {
  agent any
  options { timestamps(); disableConcurrentBuilds(); buildDiscarder(logRotator(numToKeepStr: '20')) }
  environment {
    IMAGE = 'registry.treyyoder.com/bitcoin-wallet-finder'
    TAG   = "${env.BUILD_NUMBER}"
  }
  stages {
    stage('Build image') {
      steps { sh 'docker build --pull -t $IMAGE:$TAG -t $IMAGE:latest .' }
    }
    stage('Push image') {
      steps { sh 'docker push $IMAGE:$TAG && docker push $IMAGE:latest' }
    }
  }
}
