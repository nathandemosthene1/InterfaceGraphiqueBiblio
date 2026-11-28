package gestionnaireBibliotheque;

public interface IListeEmprunts {
    boolean ajouter(Emprunt emprunt);
    Emprunt supprimer(int idEmprunt);
    Emprunt rechercher(int idEmprunt);
    boolean contient(int idEmprunt);
    int taille();
    boolean estVide();
}
