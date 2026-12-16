# Déploiement Kubernetes

Commandes à lancer depuis la racine du dépôt, cluster démarré (par exemple `minikube start`).

```sh
# 1. Espace de noms
kubectl apply -f k8s/00-namespace.yaml

# 2. Identifiants PostgreSQL, lus dans le fichier .env (jamais versionné)
kubectl -n etudiants create secret generic postgres-secret --from-env-file=.env

# 3. Base de données et application
kubectl apply -f k8s/

# 4. Attendre la fin du déploiement
kubectl -n etudiants rollout status statefulset/db
kubectl -n etudiants rollout status deployment/web

# 5. Ouvrir l'application sur http://localhost:8080
kubectl -n etudiants port-forward service/web 8080:80
```

Le fichier `.env` définit `POSTGRES_DB`, `POSTGRES_USER` et `POSTGRES_PASSWORD`.

## Image de l'application

L'image `ghcr.io/nourelhoudachoukri-star/gestion-etudiants:latest` est publiée par la CI à chaque
push sur `main`. Le paquet GHCR doit être public pour que le cluster puisse le télécharger.

Pour utiliser une image locale avec Minikube :

```sh
minikube image build -t ghcr.io/nourelhoudachoukri-star/gestion-etudiants:latest .
```
