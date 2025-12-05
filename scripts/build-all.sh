#!/usr/bin/env bash
set -e
mvn -f service-a/pom.xml clean package -DskipTests
mvn -f service-b/pom.xml clean package -DskipTests
eval $(minikube -p minikube docker-env)
docker build -t service-a:1.0 -f docker/service-a.Dockerfile service-a/
docker build -t service-b:1.0 -f docker/service-b.Dockerfile service-b/
