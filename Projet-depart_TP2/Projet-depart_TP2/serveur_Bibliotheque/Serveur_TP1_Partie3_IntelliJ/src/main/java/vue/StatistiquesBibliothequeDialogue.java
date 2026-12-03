package vue;

import gestionnaireBibliotheque.GestionnaireBibliotheque;
import observer.Observable;
import observer.Observateur;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Vector;

public class StatistiquesBibliothequeDialogue extends JDialog implements Observateur {
    private static final String[] COLONNES = {"Statistique", "Valeur"};

    private GestionnaireBibliotheque gestionnaireBibliotheque;
    private ComposantTable tableStatistiques;

    public StatistiquesBibliothequeDialogue(JFrame proprietaire, GestionnaireBibliotheque gestionnaireBibliotheque) {
        super(proprietaire, "Statistiques de la bibliotheque");
        this.gestionnaireBibliotheque = gestionnaireBibliotheque;

        tableStatistiques = new ComposantTable("Statistiques", 340, 250, COLONNES);

        JButton btnFermer = new JButton("Fermer");
        btnFermer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                dispose();
            }
        });
        JPanel panneauBouton = new JPanel();
        panneauBouton.add(btnFermer);

        this.setLayout(new BorderLayout());
        this.add(tableStatistiques, BorderLayout.CENTER);
        this.add(panneauBouton, BorderLayout.SOUTH);

        mettreAJour();
        gestionnaireBibliotheque.ajouterObservateur(this);

        this.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        this.pack();
        this.setLocationRelativeTo(proprietaire);
    }

    public void mettreAJour() {
        Vector<Vector<String>> donnees = new Vector<>();
        ajouterLigne(donnees, "Total livres", gestionnaireBibliotheque.getLivres().taille());
        ajouterLigne(donnees, "Livres disponibles", gestionnaireBibliotheque.compterLivresDisponibles());
        ajouterLigne(donnees, "Livres empruntes", gestionnaireBibliotheque.compterLivresEmpruntes());
        ajouterLigne(donnees, "Livres reserves", gestionnaireBibliotheque.compterLivresReserves());
        ajouterLigne(donnees, "Utilisateurs inscrits", gestionnaireBibliotheque.getUtilisateurs().size());
        ajouterLigne(donnees, "Utilisateurs authentifies", gestionnaireBibliotheque.getUtilisateursAuthentifies().size());
        ajouterLigne(donnees, "Emprunts en cours", gestionnaireBibliotheque.compterEmpruntsEnCours());
        ajouterLigne(donnees, "Emprunts termines", gestionnaireBibliotheque.compterEmpruntsTermines());
        ajouterLigne(donnees, "Reservations en attente", gestionnaireBibliotheque.compterReservationsEnAttente());
        tableStatistiques.mettreAJour(donnees);
    }

    private void ajouterLigne(Vector<Vector<String>> donnees, String statistique, int valeur) {
        Vector<String> ligne = new Vector<>();
        ligne.add(statistique);
        ligne.add(String.valueOf(valeur));
        donnees.add(ligne);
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

    @Override
    public void dispose() {
        gestionnaireBibliotheque.enleverObservateur(this);
        super.dispose();
    }
}