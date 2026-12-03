package vue;

import gestionnaireBibliotheque.GestionnaireBibliotheque;
import observer.Observable;
import observer.Observateur;

import javax.swing.*;
import java.awt.*;

public class PanneauConsole extends JPanel implements Observateur {
    private JTextArea console;
    private final GestionnaireBibliotheque gestionnaireBibliotheque;

    public PanneauConsole(GestionnaireBibliotheque gestionnaireBibliotheque) {
        this.gestionnaireBibliotheque = gestionnaireBibliotheque;

        console = new JTextArea(10, 80);
        console.setEditable(false);
        console.setBackground(Config.COULEUR_FOND_CONSOLE);
        console.setForeground(Config.COULEUR_TEXTE_CONSOLE);
        console.setFont(Config.FONTE_CONSOLE);

        JScrollPane scroll = new JScrollPane(console);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        this.setLayout(new BorderLayout());
        this.add(scroll, BorderLayout.CENTER);

        ajouterMessage("Console du serveur de bibliotheque.");
        ajouterMessage("En attente des commandes des clients...");
        ajouterMessage(gestionnaireBibliotheque.getDernierMessageActivite());

        gestionnaireBibliotheque.ajouterObservateur(this);
    }

    public void ajouterMessage(String message) {
        console.append(message + "\n");
    }

    @Override
    public void seMettreAJour(Observable observable) {
        final String message = gestionnaireBibliotheque.getDernierMessageActivite();
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                ajouterMessage(message);
            }
        });
    }
}