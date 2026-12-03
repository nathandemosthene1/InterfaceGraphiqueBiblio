package controleur;

import gestionnaireBibliotheque.Livre;
import vue.AjoutLivreDialogue;

import javax.swing.*;
import java.awt.event.*;

public class EcouteurAjoutLivre implements ActionListener {
    private AjoutLivreDialogue dialogue;

    public EcouteurAjoutLivre(AjoutLivreDialogue dialogue) {
        this.dialogue = dialogue;
    }

    @Override
    public void actionPerformed(ActionEvent evt) {
        String titre = dialogue.getTxtTitre().getText().trim();
        String auteur = dialogue.getTxtAuteur().getText().trim();
        String categorie = dialogue.getTxtCategorie().getText().trim();

        if (titre.isEmpty() || auteur.isEmpty() || categorie.isEmpty()) {
            JOptionPane.showMessageDialog(dialogue,
                    "Veuillez remplir le titre, l'auteur et la categorie.",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
        } else {
            // le protocole des clients separe les mots par des espaces : on les remplace par _
            titre = titre.replace(" ", "_");
            auteur = auteur.replace(" ", "_");
            categorie = categorie.replace(" ", "_");

            Livre livre = new Livre(titre, auteur, categorie);
            dialogue.getGestionnaireBibliotheque().ajouterLivre(livre); // le modele notifie la vue

            JOptionPane.showMessageDialog(dialogue,
                    "Le livre " + titre + " a ete ajoute (id " + livre.getId() + ").");
            dialogue.dispose();
        }
    }
}