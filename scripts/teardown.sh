#!/usr/bin/env bash
set -e
kubectl delete -f k8s/ --ignore-not-found
minikube stop || true
