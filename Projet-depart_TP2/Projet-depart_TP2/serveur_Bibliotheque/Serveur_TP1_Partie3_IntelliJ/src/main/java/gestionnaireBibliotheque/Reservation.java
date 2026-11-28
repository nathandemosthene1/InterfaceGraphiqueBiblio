package gestionnaireBibliotheque;

public class Reservation implements Comparable<Reservation> {
    private static int compteurID = 1;
    private static int compteurOrdreReservation = 1;

    private int id;
    private Livre livre;
    private int idUtilisateur;
    private TypeUtilisateur typeUtilisateur;
    private int ordreReservation;
    private StatutReservation statut;

    public static int prochainID() {
        return compteurID++;
    }

    public static int prochainOrdreReservation() {
        return compteurOrdreReservation++;
    }

    public Reservation(Livre livre, int idUtilisateur, TypeUtilisateur typeUtilisateur) {
        this.id = prochainID();
        this.livre = livre;
        this.idUtilisateur = idUtilisateur;
        this.typeUtilisateur = typeUtilisateur;
        this.ordreReservation = prochainOrdreReservation();
        this.statut = StatutReservation.EN_ATTENTE;
    }

    public int getId() { return id; }
    public Livre getLivre() { return livre; }
    public int getIdUtilisateur() { return idUtilisateur; }
    public TypeUtilisateur getTypeUtilisateur() { return typeUtilisateur; }
    public int getOrdreReservation() { return ordreReservation; }
    public StatutReservation getStatut() { return statut; }
    public void setStatut(StatutReservation statut) { this.statut = statut; }

    @Override
    public int compareTo(Reservation autre) {
        int prioriteCourante;
        int prioriteAutre;

        if (this.typeUtilisateur == TypeUtilisateur.PROFESSEUR) {
            prioriteCourante = 1;
        } else if (this.typeUtilisateur == TypeUtilisateur.PERSONNEL) {
            prioriteCourante = 2;
        } else {
            prioriteCourante = 3;
        }

        if (autre.typeUtilisateur == TypeUtilisateur.PROFESSEUR) {
            prioriteAutre = 1;
        } else if (autre.typeUtilisateur == TypeUtilisateur.PERSONNEL) {
            prioriteAutre = 2;
        } else {
            prioriteAutre = 3;
        }

        if (prioriteCourante < prioriteAutre) return -1;
        if (prioriteCourante > prioriteAutre) return 1;

        if (this.ordreReservation < autre.ordreReservation) return -1;
        if (this.ordreReservation > autre.ordreReservation) return 1;
        return 0;
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "id=" + id +
                ", idLivre=" + livre.getId() +
                ", idUtilisateur=" + idUtilisateur +
                ", typeUtilisateur=" + typeUtilisateur +
                ", ordreReservation=" + ordreReservation +
                ", statut=" + statut +
                '}';
    }
}
