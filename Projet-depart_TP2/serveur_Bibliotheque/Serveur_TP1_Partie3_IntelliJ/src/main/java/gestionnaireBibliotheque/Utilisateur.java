package gestionnaireBibliotheque;

public abstract class Utilisateur {
    public static final int MAX_RESERVATIONS = 10;

    private int id;
    private String nom;
    private ListeEmprunts empruntsEnCours;
    private ListeEmprunts empruntsTermines;
    private FilePrioriteReservations reservations;

    public Utilisateur(int id, String nom) {
        this.id = id;
        this.nom = nom;
        this.empruntsEnCours = new ListeEmprunts();
        this.empruntsTermines = new ListeEmprunts();
        this.reservations = new FilePrioriteReservations();
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public ListeEmprunts getEmpruntsEnCours() { return empruntsEnCours; }
    public ListeEmprunts getEmpruntsTermines() { return empruntsTermines; }
    public FilePrioriteReservations getReservations() { return reservations; }

    public void ajouterEmpruntEnCours(Emprunt emprunt) {
        empruntsEnCours.ajouter(emprunt);
    }

    public void ajouterEmpruntTermine(Emprunt emprunt) {
        empruntsTermines.ajouter(emprunt);
    }

    public Emprunt supprimerEmpruntEnCours(int idEmprunt) {
        return empruntsEnCours.supprimer(idEmprunt);
    }

    public Emprunt rechercherEmpruntEnCours(int idEmprunt) {
        return empruntsEnCours.rechercher(idEmprunt);
    }

    public Emprunt rechercherEmpruntTermine(int idEmprunt) {
        return empruntsTermines.rechercher(idEmprunt);
    }

    public boolean aDesEmpruntsEnCours() {
        return !empruntsEnCours.estVide();
    }

    public abstract int nombreMaxEmprunts();

    public boolean peutEmprunter() {
        return empruntsEnCours.taille() < nombreMaxEmprunts();
    }

    public boolean possedeReservationEnAttentePourLivre(int idLivre) {
        return reservations.contientReservationEnAttentePourLivre(idLivre);
    }

    public int nombreReservationsEnAttente() {
        return reservations.nombreReservationsEnAttente();
    }

    public boolean peutReserver() {
        return nombreReservationsEnAttente() < MAX_RESERVATIONS;
    }

    public boolean ajouterReservation(Reservation reservation) {
        if (!peutReserver()) {
            return false;
        }
        return reservations.ajouter(reservation);
    }

    public abstract double calculerPenalite(int joursRetard);
    public abstract TypeUtilisateur getTypeUtilisateur();

    @Override
    public String toString() {
        return "Utilisateur{" +
                "type=" + getTypeUtilisateur() +
                ", id=" + id +
                ", nom='" + nom + '\'' +
                ", nbEmpruntsEnCours=" + empruntsEnCours.taille() +
                ", nbEmpruntsTermines=" + empruntsTermines.taille() +
                ", nbReservationsEnAttente=" + nombreReservationsEnAttente() +
                '}';
    }
}
