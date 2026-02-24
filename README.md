# Gestion des Réservations de Salles — JPA / Hibernate

## Objectifs du projet

Ce projet permet de :

- Gérer les salles  
- Gérer les équipements  
- Gérer les utilisateurs  
- Créer des réservations  
- Vérifier la disponibilité d’une salle  
- Rechercher avec plusieurs critères  
- Paginer les résultats

## Technologies utilisées

- Java 8+
- Maven
- JPA 2.2
- Hibernate
- H2 Database (in-memory)
- Hibernate Validator
- Eclipse IDE

## Architecture du projet
![Architecture du projet](screenshots/strecture_projet.jpeg)

Modèle de données

## Entités principales

- Utilisateur
- Salle
- Reservation
- Equipement

## Relations

- Utilisateur → OneToMany → Reservation
- Salle → OneToMany → Reservation
- Salle → ManyToMany → Equipement

## Fonctionnalités testées
### Recherche de salles disponibles
![salles diponibles](screenshots/salles%20diponibles%20(1).jpeg)
![salles diponibles](screenshots/salles%20diponibles%20(2).jpeg)

### Recherche multi-critères

![Recherche multi-critères](screenshots/multi_critéres%20(1).jpeg)
![Recherche multi-critères](screenshots/multi_critéres%20(2).jpeg)
![Recherche multi-critères](screenshots/multi_critéres%20(3).jpeg)
### Pagination
![Pagination](screenshots/pagination%20(1).jpeg)
![Pagination](screenshots/pagination%20(2).jpeg)
