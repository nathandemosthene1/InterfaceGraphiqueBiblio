package vue;

import gestionnaireBibliotheque.GestionnaireBibliotheque;
import javax.swing.*;
import java.awt.*;

public class TestVue {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // 1. Créer la fenêtre
            JFrame frame = new JFrame("Test - Panneau Utilisateurs");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(800, 600);
            frame.setLayout(new BorderLayout());

            // 2. Créer le modèle
            GestionnaireBibliotheque gestionnaire = new GestionnaireBibliotheque();

            // 3. Instancier ton panneau
            PanneauUtilisateurs panneau = new PanneauUtilisateurs(gestionnaire);

            // 4. Ajouter le panneau à la fenêtre
            frame.add(panneau, BorderLayout.CENTER);
            frame.setVisible(true);
        });
    }
}