package vue;

import gestionnaireBibliotheque.GestionnaireBibliotheque;
import gestionnaireBibliotheque.Livre;
import observer.Observable;
import observer.Observateur;

import javax.swing.*;
import java.awt.*;
import java.util.Vector;

public class PanneauLivres extends JPanel implements Observateur {
    private static final String[] COLONNES = {"Id", "Titre", "Auteur", "Categorie", "Statut"};

    private final GestionnaireBibliotheque gestionnaireBibliotheque;
    private ComposantTable tableLivres;

    public PanneauLivres(GestionnaireBibliotheque gestionnaireBibliotheque) {
        this.gestionnaireBibliotheque = gestionnaireBibliotheque;
        this.tableLivres = new ComposantTable("Liste des livres", 560, 380, COLONNES);

        this.setLayout(new BorderLayout());
        this.add(tableLivres, BorderLayout.CENTER);

        mettreAJour();
        gestionnaireBibliotheque.ajouterObservateur(this);
    }

    public void mettreAJour() {
        Vector<Vector<String>> donnees = new Vector<>();

        for (Livre livre : gestionnaireBibliotheque.getLivres()) {
            Vector<String> ligne = new Vector<>();
            ligne.add(String.valueOf(livre.getId()));
            ligne.add(livre.getTitre());
            ligne.add(livre.getAuteur());
            ligne.add(livre.getCategorie());
            ligne.add(livre.getStatut().toString());
            donnees.add(ligne);
        }

        tableLivres.mettreAJour(donnees);
    }

    @Override
    public void seMettreAJour(Observable observable) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                mettreAJour();
            }
        });
    }
}