package vue;

import javax.swing.*;
import java.util.Vector;

public class TestVue {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Test Isolé de ComposantTable");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(600, 400);
            frame.setLayout(new java.awt.BorderLayout());

            // 1. Créer le composant table
            String[] colonnes = {"Id", "Titre", "Auteur"};
            ComposantTable maTable = new ComposantTable("Liste des livres", 500, 300, colonnes);

            // 2. Générer 50 fausses données avec une boucle
            Vector<Vector<String>> donneesTest = new Vector<>();

            for (int i = 1; i <= 50; i++) {
                Vector<String> ligne = new Vector<>();
                ligne.add(String.valueOf(i)); // L'ID (converti en String)

                // On alterne un peu les titres pour faire plus réaliste
                if (i % 2 == 0) {
                    ligne.add("Livre de Java - Tome " + i);
                    ligne.add("Auteur " + (char)('A' + (i % 26))); // Génère A, B, C...
                } else {
                    ligne.add("Clean Code");
                    ligne.add("Robert Martin");
                }

                donneesTest.add(ligne);
            }

            // 3. Mettre à jour la table
            maTable.mettreAJour(donneesTest);

            // 4. Afficher
            frame.add(maTable, java.awt.BorderLayout.CENTER);
            frame.setVisible(true);
        });
    }
}