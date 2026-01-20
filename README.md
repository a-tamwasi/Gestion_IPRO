# Système de Gestion I-PRO - UPC 2026

Application Java Swing pour la gestion de clients avec connexion à une base de données MySQL.

## Description

Cette application permet de :
- Enregistrer de nouveaux clients (Nom, Postnom, Téléphone, Adresse)
- Afficher la liste des clients dans un tableau
- Actualiser la liste des clients

## Prérequis

- Java JDK 17 ou supérieur
- MySQL Server (XAMPP recommandé)
- MySQL Connector/J (mysql-connector-j-9.6.0.jar ou version plus récente)

## Configuration

1. **Base de données MySQL** :
   - Créer une base de données nommée `gestion_IPRO`
   - Créer une table `CLIENT` avec les colonnes suivantes :
     ```sql
     CREATE TABLE CLIENT (
         Id_Client INT AUTO_INCREMENT PRIMARY KEY,
         Nom_Cli VARCHAR(50),
         Postnom_Cli VARCHAR(50),
         Tel_Cli VARCHAR(20),
         Adresse_Cli VARCHAR(100)
     );
     ```

2. **Paramètres de connexion** :
   - Modifier les paramètres dans `src/IProApp.java` :
     - `url` : URL de connexion MySQL
     - `user` : Nom d'utilisateur MySQL (par défaut : `root`)
     - `password` : Mot de passe MySQL

## Installation

1. Cloner le dépôt :
   ```bash
   git clone https://github.com/votre-username/Gestion_IPRO.git
   ```

2. Ajouter le driver MySQL au projet :
   - Télécharger `mysql-connector-j-9.6.0.jar` depuis https://dev.mysql.com/downloads/connector/j/
   - Ajouter le fichier JAR dans le dossier `lib/` du projet
   - Configurer le JAR comme bibliothèque dans votre IDE

## Compilation et Exécution

```bash
javac -cp "lib/mysql-connector-j-9.6.0.jar" src/IProApp.java
java -cp "src;lib/mysql-connector-j-9.6.0.jar" IProApp
```

Ou utilisez votre IDE (IntelliJ IDEA, Eclipse, etc.) pour compiler et exécuter.

## Structure du projet

```
Gestion_IPRO/
├── src/
│   └── IProApp.java          # Code source principal
├── lib/
│   └── mysql-connector-j-9.6.0.jar  # Driver MySQL
├── .gitignore
└── README.md
```

## Auteur

UPC 2026

## Licence

Ce projet est un projet éducatif.

