# Étape 1 : Utiliser une image de base légère Alpine avec OpenJDK 17
FROM openjdk:17-alpine AS builder

# Étape 2 : Définir le répertoire de travail
WORKDIR /app

# Étape 3 : Copier le fichier JAR dans l'image
COPY target/*.jar app.jar

# Étape 4 : Exposer le port sur lequel l'application Spring Boot tourne
EXPOSE 8091

# Étape 5 : Optimiser la gestion des signaux et éviter les erreurs de shutdown
ENTRYPOINT ["java", "-jar", "/app/app.jar"]