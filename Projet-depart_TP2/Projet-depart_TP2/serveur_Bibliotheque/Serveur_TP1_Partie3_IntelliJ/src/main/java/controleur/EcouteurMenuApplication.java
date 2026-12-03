package controleur;

import vue.AjoutLivreDialogue;
import vue.MiniServeurBibliothequeUI;
import vue.StatistiquesBibliothequeDialogue;

import javax.swing.*;
import java.awt.event.*;

public class EcouteurMenuApplication implements ActionListener {
    public static final String ACTION_AJOUTER_LIVRE = "AJOUTER_LIVRE";
    public static final String ACTION_STATISTIQUES = "STATISTIQUES";

    private MiniServeurBibliothequeUI fenetre;

    public EcouteurMenuApplication(MiniServeurBibliothequeUI fenetre) {
        this.fenetre = fenetre;
    }

    @Override
    public void actionPerformed(ActionEvent evt) {
        Object source = evt.getSource();
        if (source instanceof JMenuItem) {
            String action = ((JMenuItem) source).getActionCommand();
            if (ACTION_AJOUTER_LIVRE.equals(action)) {
                AjoutLivreDialogue dialogue = new AjoutLivreDialogue(fenetre, fenetre.getGestionnaireBibliotheque());
                dialogue.setVisible(true);
            } else if (ACTION_STATISTIQUES.equals(action)) {
                StatistiquesBibliothequeDialogue dialogue =
                        new StatistiquesBibliothequeDialogue(fenetre, fenetre.getGestionnaireBibliotheque());
                dialogue.setVisible(true);
            }
        }
    }
}
