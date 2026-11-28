package gestionnaireBibliotheque;

public class Emprunt {
    private static int compteurID = 1;

    private int id;
    private Livre livre;
    private int idUtilisateur;
    private int jourEmprunt;
    private int jourRetourPrevu;
    private int jourRetour;
    private StatutEmprunt statut;

    public static int prochainID() {
        return compteurID++;
    }

    public Emprunt(Livre livre, int idUtilisateur, int jourEmprunt) {
        this.id = prochainID();
        this.livre = livre;
        this.idUtilisateur = idUtilisateur;
        this.jourEmprunt = jourEmprunt;
        this.jourRetourPrevu = jourEmprunt + Livre.DUREE_MAX_EMPRUNT;
        this.jourRetour = -1;
        this.statut = StatutEmprunt.EN_COURS;
    }

    public int getId() { return id; }
    public Livre getLivre() { return livre; }
    public int getIdUtilisateur() { return idUtilisateur; }
    public int getJourEmprunt() { return jourEmprunt; }
    public int getJourRetourPrevu() { return jourRetourPrevu; }
    public int getJourRetour() { return jourRetour; }
    public StatutEmprunt getStatut() { return statut; }

    public void setStatut(StatutEmprunt statut) { this.statut = statut; }

    public boolean estEnRetard(int jourActuel) {
        return jourActuel > jourRetourPrevu;
    }

    public int calculerJoursRetard(int jourActuel) {
        if (!estEnRetard(jourActuel)) return 0;
        return jourActuel - jourRetourPrevu;
    }

    public void retourner(int jourRetour) {
        this.jourRetour = jourRetour;
        if (jourRetour <= jourRetourPrevu) {
            this.statut = StatutEmprunt.RETOURNE;
        } else {
            this.statut = StatutEmprunt.EN_RETARD;
        }
    }

    @Override
    public String toString() {
        return "Emprunt{" +
                "id=" + id +
                ", idLivre=" + livre.getId() +
                ", idUtilisateur=" + idUtilisateur +
                ", jourEmprunt=" + jourEmprunt +
                ", jourRetourPrevu=" + jourRetourPrevu +
                ", jourRetour=" + jourRetour +
                ", statut=" + statut +
                '}';
    }
}
