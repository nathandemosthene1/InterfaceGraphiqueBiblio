package gestionnaireBibliotheque;

public class Demo {
    public static void main(String[] args) {
        System.out.println("===== TEST PARTIE I =====");

        Livre livre1 = new Livre("Java", "Deitel", "Informatique");
        Livre livre2 = new Livre("CleanCode", "Martin", "Informatique");
        Livre livre3 = new Livre("Algorithmique", "Cormen", "Informatique");

        Etudiant etudiant = new Etudiant(101, "Amine");
        Personnel personnel = new Personnel(102, "Sara");
        Professeur professeur = new Professeur(103, "Nadia");

        System.out.println(livre1);
        System.out.println(etudiant);

        Emprunt emprunt = new Emprunt(livre1, etudiant.getId(), 5);
        etudiant.ajouterEmpruntEnCours(emprunt);
        livre1.setStatut(StatutLivre.EMPRUNTE);

        System.out.println(emprunt);
        System.out.println("Jours de retard au jour 50 : " + emprunt.calculerJoursRetard(50));
        System.out.println("Penalite etudiant : " + etudiant.calculerPenalite(emprunt.calculerJoursRetard(50)));

        Reservation r1 = new Reservation(livre1, etudiant.getId(), etudiant.getTypeUtilisateur());
        Reservation r2 = new Reservation(livre1, professeur.getId(), professeur.getTypeUtilisateur());
        Reservation r3 = new Reservation(livre1, personnel.getId(), personnel.getTypeUtilisateur());

        FilePrioriteReservations file = new FilePrioriteReservations();
        file.ajouter(r1);
        file.ajouter(r2);
        file.ajouter(r3);

        System.out.println("Reservation prioritaire : " + file.retirerPourLivre(livre1.getId()));

        System.out.println("\n===== TEST PARTIE II =====");

        GestionnaireBibliotheque gestionnaire = new GestionnaireBibliotheque();
        gestionnaire.ajouterLivre(livre2);
        gestionnaire.ajouterLivre(livre3);

        System.out.println(gestionnaire.traiterCommande(1, "REGISTER", "201 ETUDIANT Karim"));
        System.out.println(gestionnaire.traiterCommande(2, "REGISTER", "202 PROFESSEUR Leila"));
        System.out.println(gestionnaire.traiterCommande(1, "ID", "201"));
        System.out.println(gestionnaire.traiterCommande(2, "ID", "202"));
        System.out.println(gestionnaire.traiterCommande(1, "BOOKS", ""));
        System.out.println(gestionnaire.traiterCommande(1, "BORROW", livre2.getId() + " 10"));
        System.out.println(gestionnaire.traiterCommande(2, "RESERVE", String.valueOf(livre2.getId())));
        System.out.println(gestionnaire.traiterCommande(1, "INFO", ""));
        System.out.println(gestionnaire.traiterCommande(1, "PENALTY", "2 60"));
        System.out.println(gestionnaire.traiterCommande(1, "RETURN", "2 60"));
        System.out.println(gestionnaire.traiterCommande(1, "EXIT", ""));
    }
}
