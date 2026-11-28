Projet serveur - Partie III

Modifications effectuees selon la version TP_V4(4).docx :

1. Ajout des classes des parties I et II dans le package :
   src/main/java/gestionnaireBibliotheque

2. Modification de la classe :
   src/main/java/com/atoudeft/serveur/GestionnaireEvenementServeur.java

   Le traitement qui transformait la commande en majuscules a ete remplace par un appel a :
   gestionnaireBibliotheque.traiterCommande(idConnexion, typeCommande, argument)

3. Comme la classe Evenement du noyau fourni ne contient pas de methode getConnexion(),
   l'objet Connexion est recupere a partir de evenement.getSource(), comme dans le code fourni.
   L'identifiant de connexion est ensuite obtenu avec :
   System.identityHashCode(cnx)

4. Correction minimale de Main.java :
   Le fichier fourni contenait une erreur de syntaxe autour de System.out.println.
   La correction a ete faite uniquement pour permettre au projet serveur de compiler et s'executer.

Compilation testee avec :
   javac -encoding ISO-8859-1

Remarque importante :
   Le gestionnaire de bibliotheque est cree vide. Les utilisateurs peuvent etre ajoutes avec REGISTER.
   Les livres doivent etre ajoutes manuellement dans le code si vous voulez tester BORROW/RESERVE avec des livres existants,
   car l'enonce ne fournit pas de commande ADD_BOOK.
