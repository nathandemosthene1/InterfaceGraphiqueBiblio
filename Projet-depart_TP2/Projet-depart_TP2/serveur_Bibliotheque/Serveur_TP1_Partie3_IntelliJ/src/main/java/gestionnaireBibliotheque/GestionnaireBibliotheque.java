package gestionnaireBibliotheque;

import observer.Observable;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class GestionnaireBibliotheque extends Observable {
    private Map<Integer, Utilisateur> utilisateurs;
    private Map<Integer, Utilisateur> utilisateursAuthentifies;
    private ListeLivres livres;
    private FilePrioriteReservations reservationsEnAttente;
    private String dernierMessageActivite;

    public GestionnaireBibliotheque() {
        utilisateurs = new HashMap<>();
        utilisateursAuthentifies = new HashMap<>();
        livres = new ListeLivres();
        reservationsEnAttente = new FilePrioriteReservations();

        initialiserDonneesDepart();
    }

    private void initialiserDonneesDepart() {
        // Donnees de depart pour faciliter les tests du serveur et du futur TP d'interface graphique.
        livres.ajouter(new Livre("Java", "Deitel", "Informatique"));
        livres.ajouter(new Livre("CleanCode", "Martin", "Informatique"));
        livres.ajouter(new Livre("Algorithmique", "Cormen", "Informatique"));
        livres.ajouter(new Livre("POO", "Horstmann", "Informatique"));
        livres.ajouter(new Livre("Structures", "Laflamme", "Informatique"));
        livres.ajouter(new Livre("Reseaux", "Tanenbaum", "Informatique"));
        livres.ajouter(new Livre("BasesDeDonnees", "Garcia", "Informatique"));
        livres.ajouter(new Livre("Web", "Nielsen", "Informatique"));
        livres.ajouter(new Livre("GenieLogiciel", "Sommerville", "Informatique"));
        livres.ajouter(new Livre("UML", "Fowler", "Informatique"));
        livres.ajouter(new Livre("Mathematiques", "Tremblay", "Sciences"));
        livres.ajouter(new Livre("Physique", "Gagnon", "Sciences"));
        livres.ajouter(new Livre("Communication", "Roy", "General"));
        livres.ajouter(new Livre("GestionProjet", "Bouchard", "Gestion"));
        livres.ajouter(new Livre("Ethique", "Lavoie", "General"));

        utilisateurs.put(101, new Etudiant(101, "Olivier"));
        utilisateurs.put(102, new Etudiant(102, "Camille"));
        utilisateurs.put(103, new Etudiant(103, "William"));
        utilisateurs.put(201, new Personnel(201, "Sophie"));
        utilisateurs.put(202, new Personnel(202, "Mathieu"));
        utilisateurs.put(301, new Professeur(301, "Isabelle"));
        utilisateurs.put(302, new Professeur(302, "Jean"));

        dernierMessageActivite = "Chargement initial des " + livres.taille() + " livres et des "
                + utilisateurs.size() + " utilisateurs.";
    }

    public void ajouterLivre(Livre livre) {
        if (livres.ajouter(livre)) {
            dernierMessageActivite = "Ajout du livre " + livre.getTitre() + " (id " + livre.getId()
                    + ") a partir de l'interface graphique.";
            notifierObservateurs();
        }
    }

    public void ajouterUtilisateur(Utilisateur utilisateur) {
        utilisateurs.put(utilisateur.getId(), utilisateur);
        dernierMessageActivite = "Ajout de l'utilisateur " + utilisateur.getNom()
                + " (id " + utilisateur.getId() + ").";
        notifierObservateurs();
    }
    public ListeLivres getLivres() {
        return livres;
    }

    public Map<Integer, Utilisateur> getUtilisateurs() {
        return utilisateurs;
    }

    public Map<Integer, Utilisateur> getUtilisateursAuthentifies() {
        return utilisateursAuthentifies;
    }

    public String getDernierMessageActivite() {
        return dernierMessageActivite;
    }

    public boolean estAuthentifie(Utilisateur utilisateur) {
        return utilisateursAuthentifies.containsValue(utilisateur);
    }

    public int compterLivresDisponibles() {
        return compterLivresParStatut(StatutLivre.DISPONIBLE);
    }

    public int compterLivresEmpruntes() {
        return compterLivresParStatut(StatutLivre.EMPRUNTE);
    }

    public int compterLivresReserves() {
        return compterLivresParStatut(StatutLivre.RESERVE);
    }

    public int compterEmpruntsEnCours() {
        int total = 0;
        for (Utilisateur utilisateur : utilisateurs.values()) {
            total += utilisateur.getEmpruntsEnCours().taille();
        }
        return total;
    }

    public int compterEmpruntsTermines() {
        int total = 0;
        for (Utilisateur utilisateur : utilisateurs.values()) {
            total += utilisateur.getEmpruntsTermines().taille();
        }
        return total;
    }

    public int compterReservationsEnAttente() {
        return reservationsEnAttente.nombreReservationsEnAttente();
    }

    private int compterLivresParStatut(StatutLivre statut) {
        int compteur = 0;
        for (Livre livre : livres) {
            if (livre.getStatut() == statut) {
                compteur++;
            }
        }
        return compteur;
    }

    public String traiterCommande(int idConnexion, String typeCommande, String argument) {
        String reponse;

        if (typeCommande == null) {
            typeCommande = "";
        }

        typeCommande = typeCommande.trim().toUpperCase();

        if (argument == null) {
            argument = "";
        }

        switch (typeCommande) {
            case "REGISTER":
                reponse = traiterREGISTER(argument);
                break;
            case "ID":
                reponse = traiterID(idConnexion, argument);
                break;
            case "BOOKS":
                reponse = traiterBOOKS();
                break;
            case "BORROW":
                reponse = traiterBORROW(idConnexion, argument);
                break;
            case "RETURN":
                reponse = traiterRETURN(idConnexion, argument);
                break;
            case "RESERVE":
                reponse = traiterRESERVE(idConnexion, argument);
                break;
            case "INFO":
                reponse = traiterINFO(idConnexion, argument);
                break;
            case "PENALTY":
                reponse = traiterPENALTY(idConnexion, argument);
                break;
            case "EXIT":
                reponse = traiterEXIT(idConnexion);
                break;
            default:
                reponse = "COMMAND_ERROR";
        }
        if ("COMMAND_ERROR".equals(reponse)) {
            dernierMessageActivite = "Commande non reconnue : " + typeCommande + ".";
        } else if (reponse.endsWith("_ERROR")) {
            dernierMessageActivite = "Commande " + typeCommande + " refusee : " + reponse + ".";
        }

        notifierObservateurs();
        return reponse;
    }

    public String traiterID(int idConnexion, String argument) {
        if (utilisateursAuthentifies.containsKey(idConnexion)) {
            return "ALREADY_AUTHENTIFIED_ERROR";
        }

        String[] arguments = argument.trim().split("\\s+");
        if (argument.trim().isEmpty() || arguments.length != 1) {
            return "BAD_ARGUMENT_ERROR";
        }

        int idUtilisateur;
        try {
            idUtilisateur = Integer.parseInt(arguments[0]);
        } catch (NumberFormatException e) {
            return "BAD_ARGUMENT_ERROR";
        }

        Utilisateur utilisateur = utilisateurs.get(idUtilisateur);

        if (utilisateur == null) {
            return "BAD_ARGUMENT_ERROR";
        }

        if (utilisateursAuthentifies.containsValue(utilisateur)) {
            return "TOO_MANY_CONNECTIONS_ERROR";
        }

        utilisateursAuthentifies.put(idConnexion, utilisateur);
        dernierMessageActivite = "Authentification de " + utilisateur.getNom()
                + " (id " + utilisateur.getId() + ").";
        return "AUTHORIZED " + utilisateur.getId() + " " + utilisateur.getNom();
    }

    public String traiterBOOKS() {
        String reponse = "BOOKS " + livres.taille();

        for (Livre livre : livres) {
            reponse += " {" + livre.getId() + " "
                    + livre.getTitre() + " "
                    + livre.getAuteur() + " "
                    + livre.getCategorie() + " "
                    + livre.getStatut() + "}";
        }

        dernierMessageActivite = "Envoi de la liste des livres au client.";
        return reponse;
    }

    public String traiterBORROW(int idConnexion, String argument) {
        Utilisateur utilisateur = utilisateursAuthentifies.get(idConnexion);

        if (utilisateur == null) {
            return "AUTHENTICATION_ERROR";
        }

        String[] arguments = argument.trim().split("\\s+");
        if (argument.trim().isEmpty() || arguments.length != 2) {
            return "BAD_ARGUMENT_ERROR";
        }

        int idLivre;
        int jour;

        try {
            idLivre = Integer.parseInt(arguments[0]);
            jour = Integer.parseInt(arguments[1]);
        } catch (NumberFormatException e) {
            return "BAD_ARGUMENT_ERROR";
        }

        Livre livre = livres.rechercher(idLivre);

        if (livre == null) {
            return "BOOK_NOT_FOUND_ERROR";
        }

        if (livre.getStatut() != StatutLivre.DISPONIBLE) {
            return "BOOK_NOT_AVAILABLE_ERROR";
        }

        if (!utilisateur.peutEmprunter()) {
            return "BORROW_LIMIT_ERROR";
        }

        Emprunt emprunt = new Emprunt(livre, utilisateur.getId(), jour);
        utilisateur.ajouterEmpruntEnCours(emprunt);
        livre.setStatut(StatutLivre.EMPRUNTE);

        dernierMessageActivite = utilisateur.getNom() + " a emprunte le livre " + livre.getTitre()
                + " (emprunt " + emprunt.getId() + ", retour prevu au jour "
                + emprunt.getJourRetourPrevu() + ").";
        return "BORROW_OK " + emprunt.getId() + " "
                + livre.getId() + " "
                + emprunt.getJourRetourPrevu();
    }

    public String traiterRETURN(int idConnexion, String argument) {
        Utilisateur utilisateur = utilisateursAuthentifies.get(idConnexion);

        if (utilisateur == null) {
            return "AUTHENTICATION_ERROR";
        }

        String[] arguments = argument.trim().split("\\s+");
        if (argument.trim().isEmpty() || arguments.length != 2) {
            return "BAD_ARGUMENT_ERROR";
        }

        int idEmprunt;
        int jourRetour;

        try {
            idEmprunt = Integer.parseInt(arguments[0]);
            jourRetour = Integer.parseInt(arguments[1]);
        } catch (NumberFormatException e) {
            return "BAD_ARGUMENT_ERROR";
        }

        Emprunt emprunt = utilisateur.supprimerEmpruntEnCours(idEmprunt);

        if (emprunt == null) {
            return "BAD_BORROW_ERROR";
        }

        emprunt.retourner(jourRetour);
        utilisateur.ajouterEmpruntTermine(emprunt);

        Livre livre = emprunt.getLivre();
        Reservation reservation = reservationsEnAttente.retirerPourLivre(livre.getId());

        if (reservation == null) {
            livre.setStatut(StatutLivre.DISPONIBLE);
            dernierMessageActivite = utilisateur.getNom() + " a retourne le livre " + livre.getTitre() + ".";
            return "RETURN_OK " + emprunt.getId() + " " + livre.getId();
        }

        reservation.setStatut(StatutReservation.ATTRIBUEE);

        Utilisateur utilisateurPrioritaire = utilisateurs.get(reservation.getIdUtilisateur());
        Emprunt nouvelEmprunt = new Emprunt(livre, utilisateurPrioritaire.getId(), jourRetour);
        utilisateurPrioritaire.ajouterEmpruntEnCours(nouvelEmprunt);

        if (reservationsEnAttente.contientReservationEnAttentePourLivre(livre.getId())) {
            livre.setStatut(StatutLivre.RESERVE);
        } else {
            livre.setStatut(StatutLivre.EMPRUNTE);
        }

        dernierMessageActivite = utilisateur.getNom() + " a retourne le livre " + livre.getTitre()
                + " ; il est attribue a " + utilisateurPrioritaire.getNom()
                + " (reservation " + reservation.getId() + ").";
        return "RESERVATION_ASSIGNED " + nouvelEmprunt.getId() + " " + livre.getId();
    }

    public String traiterRESERVE(int idConnexion, String argument) {
        Utilisateur utilisateur = utilisateursAuthentifies.get(idConnexion);

        if (utilisateur == null) {
            return "AUTHENTICATION_ERROR";
        }

        String[] arguments = argument.trim().split("\\s+");
        if (argument.trim().isEmpty() || arguments.length != 1) {
            return "BAD_ARGUMENT_ERROR";
        }

        int idLivre;

        try {
            idLivre = Integer.parseInt(arguments[0]);
        } catch (NumberFormatException e) {
            return "BAD_ARGUMENT_ERROR";
        }

        Livre livre = livres.rechercher(idLivre);

        if (livre == null) {
            return "BOOK_NOT_FOUND_ERROR";
        }

        if (livre.getStatut() == StatutLivre.DISPONIBLE) {
            return "BOOK_ALREADY_AVAILABLE_ERROR";
        }

        if (!utilisateur.peutReserver()) {
            return "RESERVATION_LIMIT_ERROR";
        }

        if (utilisateur.possedeReservationEnAttentePourLivre(idLivre)) {
            return "BAD_ARGUMENT_ERROR";
        }

        Reservation reservation = new Reservation(livre, utilisateur.getId(), utilisateur.getTypeUtilisateur());
        reservationsEnAttente.ajouter(reservation);
        utilisateur.ajouterReservation(reservation);
        livre.setStatut(StatutLivre.RESERVE);

        dernierMessageActivite = utilisateur.getNom() + " a reserve le livre " + livre.getTitre()
                + " (reservation " + reservation.getId() + ").";
        return "RESERVATION_OK " + reservation.getId() + " " + livre.getId();
    }

    public String traiterINFO(int idConnexion, String argument) {
        Utilisateur utilisateur = utilisateursAuthentifies.get(idConnexion);

        if (utilisateur == null) {
            return "AUTHENTICATION_ERROR";
        }

        argument = argument.trim();

        if (argument.isEmpty()) {
            String reponse = "INFO " + utilisateur.getEmpruntsEnCours().taille();

            for (Emprunt emprunt : utilisateur.getEmpruntsEnCours()) {
                reponse += " {" + emprunt.getId() + " "
                        + emprunt.getLivre().getId() + " "
                        + emprunt.getJourEmprunt() + " "
                        + emprunt.getJourRetourPrevu() + " "
                        + emprunt.getStatut() + "}";
            }

            dernierMessageActivite = "Envoi des emprunts en cours de " + utilisateur.getNom() + ".";
            return reponse;
        }

        String[] arguments = argument.split("\\s+");
        if (arguments.length != 1) {
            return "BAD_ARGUMENT_ERROR";
        }

        int idEmprunt;

        try {
            idEmprunt = Integer.parseInt(arguments[0]);
        } catch (NumberFormatException e) {
            return "BAD_ARGUMENT_ERROR";
        }

        Emprunt emprunt = utilisateur.rechercherEmpruntEnCours(idEmprunt);

        if (emprunt == null) {
            return "BAD_BORROW_ERROR";
        }

        dernierMessageActivite = "Envoi des informations de l'emprunt " + emprunt.getId()
                + " a " + utilisateur.getNom() + ".";
        return "INFO 1 {" + emprunt.getId() + " "
                + emprunt.getLivre().getId() + " "
                + emprunt.getJourEmprunt() + " "
                + emprunt.getJourRetourPrevu() + " "
                + emprunt.getStatut() + "}";
    }

    public String traiterPENALTY(int idConnexion, String argument) {
        Utilisateur utilisateur = utilisateursAuthentifies.get(idConnexion);

        if (utilisateur == null) {
            return "AUTHENTICATION_ERROR";
        }

        String[] arguments = argument.trim().split("\\s+");
        if (argument.trim().isEmpty() || arguments.length != 2) {
            return "BAD_ARGUMENT_ERROR";
        }

        int idEmprunt;
        int jourActuel;

        try {
            idEmprunt = Integer.parseInt(arguments[0]);
            jourActuel = Integer.parseInt(arguments[1]);
        } catch (NumberFormatException e) {
            return "BAD_ARGUMENT_ERROR";
        }

        Emprunt emprunt = utilisateur.rechercherEmpruntEnCours(idEmprunt);

        if (emprunt == null) {
            emprunt = utilisateur.rechercherEmpruntTermine(idEmprunt);
        }

        if (emprunt == null) {
            return "BAD_BORROW_ERROR";
        }

        int joursRetard = emprunt.calculerJoursRetard(jourActuel);
        double montant = utilisateur.calculerPenalite(joursRetard);

        dernierMessageActivite = String.format(Locale.US,
                "Penalite de %s pour l'emprunt %d : %.2f $ (%d jour(s) de retard).",
                utilisateur.getNom(), emprunt.getId(), montant, joursRetard);
        return String.format(Locale.US, "PENALTY %.2f %d", montant, joursRetard);
    }

    public String traiterREGISTER(String argument) {
        String[] arguments = argument.trim().split("\\s+");
        if (argument.trim().isEmpty() || arguments.length != 3) {
            return "BAD_ARGUMENT_ERROR";
        }

        int idUtilisateur;

        try {
            idUtilisateur = Integer.parseInt(arguments[0]);
        } catch (NumberFormatException e) {
            return "BAD_ARGUMENT_ERROR";
        }

        if (utilisateurs.containsKey(idUtilisateur)) {
            return "BAD_ARGUMENT_ERROR";
        }

        TypeUtilisateur typeUtilisateur;

        try {
            typeUtilisateur = TypeUtilisateur.valueOf(arguments[1].toUpperCase());
        } catch (IllegalArgumentException e) {
            return "BAD_ARGUMENT_ERROR";
        }

        String nom = arguments[2];
        Utilisateur utilisateur;

        switch (typeUtilisateur) {
            case ETUDIANT:
                utilisateur = new Etudiant(idUtilisateur, nom);
                break;
            case PERSONNEL:
                utilisateur = new Personnel(idUtilisateur, nom);
                break;
            case PROFESSEUR:
                utilisateur = new Professeur(idUtilisateur, nom);
                break;
            default:
                return "BAD_ARGUMENT_ERROR";
        }

        utilisateurs.put(idUtilisateur, utilisateur);
        dernierMessageActivite = "Enregistrement de l'utilisateur " + nom + " (id " + idUtilisateur
                + ", " + typeUtilisateur + ").";
        return "REGISTERED " + idUtilisateur + " " + nom;
    }

    public String traiterEXIT(int idConnexion) {
        if (!utilisateursAuthentifies.containsKey(idConnexion)) {
            return "AUTHENTICATION_ERROR";
        }

        Utilisateur utilisateur = utilisateursAuthentifies.remove(idConnexion);
        dernierMessageActivite = "Deconnexion de " + utilisateur.getNom()
                + " (id " + utilisateur.getId() + ").";
        return "END";
    }
}