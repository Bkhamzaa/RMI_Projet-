📌 Description du projet

Ce projet montre une simple application distribuée basée sur Java RMI.
L’objectif est de permettre à un client d’appeler une méthode située sur un serveur distant pour convertir un montant en dinars tunisiens (TND) vers des euros (EUR).

L’échange entre les deux applications est entièrement géré par les mécanismes RMI : stub, registre, transport réseau.

🏗️ Architecture

Le projet est composé de trois parties :

✔ 1. Interface distante

Définit la méthode disponible pour les clients :

double toEuro(double montant)

✔ 2. Serveur RMI

Implémente l’interface distante

Démarre un rmiregistry interne

Publie l’objet distant sous le nom "converter"

✔ 3. Client RMI

Se connecte au registre du serveur

Récupère le stub de "converter"

Exécute la méthode distante et affiche le résultat

📁 Structure du projet
/RMI_Projet
│
├── CurrencyConverter.java          # Interface distante
├── CurrencyConverterImpl.java      # Implémentation serveur
├── ServerApp.java                  # Application serveur
└── ClientApp.java                  # Application cliente
