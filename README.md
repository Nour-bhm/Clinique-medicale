# Gestion d'une clinique médicale

Projet Java réalisé dans le cadre d'un **TP du module Programmation Orientée Objet (POO)**.

Il s'agit d'une application console permettant de gérer une clinique médicale : patients, personnel médical, consultations et ordonnances. Elle propose une interface interactive dans le terminal et centralise les opérations dans la classe `CliniqueMedicale`.

Les données sont conservées uniquement en mémoire pendant l'exécution : elles sont réinitialisées lorsque l'application est fermée. Le projet n'utilise ni base de données ni interface graphique.

## Objectifs du projet

Ce TP met en pratique la conception d'un ensemble de classes métier reliées entre elles, puis leur utilisation depuis une application console. L'utilisateur peut notamment créer des objets médicaux, les organiser dans des collections et effectuer des opérations de recherche et d'affichage.

## Fonctionnalités principales

### Gestion des patients

- enregistrer un patient avec son identité, sa date de naissance, son téléphone, son numéro de sécurité sociale et son groupe sanguin ;
- consulter un dossier médical ;
- ajouter des antécédents médicaux ;
- afficher la liste des patients.

### Gestion du personnel

- ajouter des médecins avec leur spécialité, leur numéro d'ordre et leur tarif de consultation ;
- ajouter des infirmiers avec leur service et leur grade ;
- afficher tout le personnel ou filtrer l'affichage des médecins.

### Consultations

- créer une consultation associée à un patient et à un médecin ;
- renseigner la date, l'heure, le diagnostic et éventuellement des notes ;
- empêcher la création d'un rendez-vous sur un créneau trop proche d'une consultation existante pour le même médecin ;
- afficher toutes les consultations ou les consultations d'un patient/d'un médecin.

### Ordonnances

- créer une ordonnance à partir d'une consultation ;
- ajouter à cette ordonnance des médicaments contenant un nom, un dosage, une durée et des contre-indications ;
- afficher les informations associées à la consultation et à l'ordonnance.

### Tableau de bord

Le tableau de bord affiche le nombre de patients, de médecins, d'infirmiers et de consultations, ainsi que les revenus du jour calculés à partir des consultations concernées.

## Modèle du projet

- `Personne` est une classe abstraite commune aux patients et au personnel médical.
- `Patient` hérite de `Personne` et contient son groupe sanguin, son numéro de sécurité sociale et ses antécédents.
- `PersonnelMedical` est une classe abstraite héritant de `Personne` ; elle représente les propriétés communes au personnel (matricule, date d'embauche et salaire).
- `Medecin` et `Infirmier` spécialisent `PersonnelMedical`.
- `Consultation` relie un patient à un médecin et contient la date, le diagnostic, les notes, le statut et une éventuelle ordonnance.
- `Ordonnance` est liée à une consultation et peut contenir plusieurs `Medicament`.
- `CliniqueMedicale` centralise les collections de patients, de personnel et de consultations, ainsi que les opérations de gestion.
- Les exceptions personnalisées signalent notamment un patient introuvable, un médecin indisponible ou une ordonnance invalide.

## Organisation du projet

- `src/Main.java` : point d'entrée et interface console ;
- `src/classes` : classes métier ;
- `src/gestion` : gestion globale de la clinique ;
- `src/exception` : exceptions spécifiques au projet.

## Concepts POO utilisés

L'encapsulation est assurée par les attributs privés et les accesseurs/mutateurs. L'héritage organise les personnes et le personnel médical. Les méthodes abstraites et le polymorphisme permettent d'adapter l'affichage selon le type de personne. Les collections Java sont utilisées pour gérer les listes d'objets, et les exceptions personnalisées permettent de traiter les situations métier anormales.

## Exécution rapide

Un JDK doit être installé. Depuis la racine du projet, dans un terminal :

```powershell
javac -d build (Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName })
java -cp build Main
```

Sous Linux/macOS :

```bash
find src -name "*.java" -print > sources.txt
javac -d build @sources.txt
java -cp build Main
```

Le projet peut également être exécuté depuis VS Code avec l'extension Java en ouvrant `src/Main.java` et en lançant la méthode `main`.
