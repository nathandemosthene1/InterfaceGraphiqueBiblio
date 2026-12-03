package controleur;

import gestionnaireBibliotheque.Utilisateur;
import vue.InfosUtilisateurDialogue;
import vue.PanneauUtilisateurs;

import java.awt.event.*;

public class EcouteurListeUtilisateurs extends MouseAdapter {
    private final PanneauUtilisateurs panneauUtilisateurs;

    public EcouteurListeUtilisateurs(PanneauUtilisateurs panneauUtilisateurs) {
        this.panneauUtilisateurs = panneauUtilisateurs;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (e.getClickCount() == 2) {
            int ligne = panneauUtilisateurs.ligneSelectionnee();
            Utilisateur utilisateur = panneauUtilisateurs.getUtilisateurAffiche(ligne);
            if (utilisateur != null) {
                InfosUtilisateurDialogue dialogue = new InfosUtilisateurDialogue(null,
                        panneauUtilisateurs.getGestionnaireBibliotheque(), utilisateur.getId());
                dialogue.setVisible(true);
            }
        }
    }
}