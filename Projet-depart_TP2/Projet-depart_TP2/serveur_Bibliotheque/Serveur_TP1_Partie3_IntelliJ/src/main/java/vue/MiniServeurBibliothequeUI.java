package vue;

import controleur.EcouteurListeUtilisateurs;
import controleur.EcouteurMenuApplication;
import gestionnaireBibliotheque.GestionnaireBibliotheque;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MiniServeurBibliothequeUI extends JFrame {
    private final GestionnaireBibliotheque gestionnaireBibliotheque;
    private PanneauUtilisateurs panneauUtilisateurs;
    private PanneauLivres panneauLivres;
    private PanneauConsole panneauConsole;
    private JMenuItem itemAjouterLivre;
    private JMenuItem itemStatistiques;
    private JMenuItem itemQuitter;

    public MiniServeurBibliothequeUI(GestionnaireBibliotheque gestionnaireBibliotheque) {
        this.gestionnaireBibliotheque = gestionnaireBibliotheque;
        initialiserComposants();
        configurerFenetrePrincipale();
    }

    private void configurerFenetrePrincipale() {
        this.setTitle("Gestionnaire de bibliotheque");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.pack();
        this.setLocationRelativeTo(null);
    }

    private void initialiserComposants() {
        JMenuBar barre = new JMenuBar();
        JMenu menuApplication = new JMenu("Application");
        itemAjouterLivre = new JMenuItem("Ajouter un livre");
        itemStatistiques = new JMenuItem("Afficher les statistiques");
        itemQuitter = new JMenuItem("Quitter l'application");
        menuApplication.add(itemAjouterLivre);
        menuApplication.add(itemStatistiques);
        menuApplication.addSeparator();
        menuApplication.add(itemQuitter);
        barre.add(menuApplication);
        this.setJMenuBar(barre);

        panneauUtilisateurs = new PanneauUtilisateurs(gestionnaireBibliotheque);
        panneauLivres = new PanneauLivres(gestionnaireBibliotheque);
        panneauConsole = new PanneauConsole(gestionnaireBibliotheque);

        JPanel panneauHaut = new JPanel(new GridLayout(1, 2, 10, 0));
        panneauHaut.add(panneauUtilisateurs);
        panneauHaut.add(panneauLivres);

        this.setLayout(new BorderLayout(0, 10));
        this.add(panneauHaut, BorderLayout.CENTER);
        this.add(panneauConsole, BorderLayout.SOUTH);

        // Ecouteurs
        itemAjouterLivre.setActionCommand(EcouteurMenuApplication.ACTION_AJOUTER_LIVRE);
        itemStatistiques.setActionCommand(EcouteurMenuApplication.ACTION_STATISTIQUES);
        EcouteurMenuApplication ecouteurMenu = new EcouteurMenuApplication(this);
        itemAjouterLivre.addActionListener(ecouteurMenu);
        itemStatistiques.addActionListener(ecouteurMenu);

        itemQuitter.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                System.exit(0);
            }
        });

        panneauUtilisateurs.enregistrerEcouteur(new EcouteurListeUtilisateurs(panneauUtilisateurs));
    }

    public GestionnaireBibliotheque getGestionnaireBibliotheque() {
        return gestionnaireBibliotheque;
    }
}