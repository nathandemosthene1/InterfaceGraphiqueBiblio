package gestionnaireBibliotheque;

public interface IListeLivres {
    boolean ajouter(Livre livre);
    Livre supprimer(int idLivre);
    Livre rechercher(int idLivre);
    boolean contient(int idLivre);
    int taille();
    boolean estVide();
}
