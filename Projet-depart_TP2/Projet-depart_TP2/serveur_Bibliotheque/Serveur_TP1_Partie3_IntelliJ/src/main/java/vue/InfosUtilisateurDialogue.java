package vue;

import gestionnaireBibliotheque.Emprunt;
import gestionnaireBibliotheque.GestionnaireBibliotheque;
import gestionnaireBibliotheque.Reservation;
import gestionnaireBibliotheque.Utilisateur;
import observer.Observable;
import observer.Observateur;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Vector;

public class InfosUtilisateurDialogue extends JDialog implements Observateur {
    private final GestionnaireBibliotheque gestionnaireBibliotheque;
    private final int idUtilisateur;
    private ComposantTable grilleEmpruntsEnCours;
    private ComposantTable grilleEmpruntsTermines;
    private ComposantTable grilleReservations;

    private JLabel lblId;
    private JLabel lblNom;
    private JLabel lblType;

    public InfosUtilisateurDialogue(JFrame proprietaire, GestionnaireBibliotheque gestionnaireBibliotheque,
                                    int idUtilisateur) {
        super(proprietaire, "Informations utilisateur");
        this.gestionnaireBibliotheque = gestionnaireBibliotheque;
        this.idUtilisateur = idUtilisateur;

        initialiserComposants();
        mettreAJour();
        gestionnaireBibliotheque.ajouterObservateur(this);

        this.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        this.pack();
        this.setLocationRelativeTo(proprietaire);
    }

    private void initialiserComposants() {
        lblId = new JLabel();
        lblNom = new JLabel();
        lblType = new JLabel();
        JPanel panneauInfos = new JPanel(new GridLayout(3, 1));
        panneauInfos.add(lblId);
        panneauInfos.add(lblNom);
        panneauInfos.add(lblType);

        grilleEmpruntsEnCours = new ComposantTable("Emprunts en cours", 300, 300,
                new String[]{"Id", "Livre", "Jour", "Retour prevu", "Statut"});
        grilleEmpruntsTermines = new ComposantTable("Emprunts termines", 260, 300,
                new String[]{"Id", "Livre", "Jour retour", "Statut"});
        grilleReservations = new ComposantTable("Reservations", 220, 300,
                new String[]{"Id", "Livre", "Statut"});
        JPanel panneauTables = new JPanel(new GridLayout(1, 3, 5, 0));
        panneauTables.add(grilleEmpruntsEnCours);
        panneauTables.add(grilleEmpruntsTermines);
        panneauTables.add(grilleReservations);

        JButton btnFermer = new JButton("Fermer");
        btnFermer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                dispose();
            }
        });
        JPanel panneauBouton = new JPanel();
        panneauBouton.add(btnFermer);

        this.setLayout(new BorderLayout(10, 10));
        this.add(panneauInfos, BorderLayout.WEST);
        this.add(panneauTables, BorderLayout.CENTER);
        this.add(panneauBouton, BorderLayout.SOUTH);
    }

    public void mettreAJour() {
        Utilisateur utilisateur = gestionnaireBibliotheque.getUtilisateurs().get(idUtilisateur);
        if (utilisateur == null) {
            return;
        }

        lblId.setText("Id : " + utilisateur.getId());
        lblNom.setText("Nom : " + utilisateur.getNom());
        lblType.setText("Type : " + utilisateur.getTypeUtilisateur());

        Vector<Vector<String>> enCours = new Vector<>();
        for (Emprunt emprunt : utilisateur.getEmpruntsEnCours()) {
            Vector<String> ligne = new Vector<>();
            ligne.add(String.valueOf(emprunt.getId()));
            ligne.add(emprunt.getLivre().getTitre());
            ligne.add(String.valueOf(emprunt.getJourEmprunt()));
            ligne.add(String.valueOf(emprunt.getJourRetourPrevu()));
            ligne.add(emprunt.getStatut().toString());
            enCours.add(ligne);
        }
        grilleEmpruntsEnCours.mettreAJour(enCours);

        Vector<Vector<String>> termines = new Vector<>();
        for (Emprunt emprunt : utilisateur.getEmpruntsTermines()) {
            Vector<String> ligne = new Vector<>();
            ligne.add(String.valueOf(emprunt.getId()));
            ligne.add(emprunt.getLivre().getTitre());
            ligne.add(String.valueOf(emprunt.getJourRetour()));
            ligne.add(emprunt.getStatut().toString());
            termines.add(ligne);
        }
        grilleEmpruntsTermines.mettreAJour(termines);

        Vector<Vector<String>> reservations = new Vector<>();
        for (Reservation reservation : utilisateur.getReservations()) {
            Vector<String> ligne = new Vector<>();
            ligne.add(String.valueOf(reservation.getId()));
            ligne.add(reservation.getLivre().getTitre());
            ligne.add(reservation.getStatut().toString());
            reservations.add(ligne);
        }
        grilleReservations.mettreAJour(reservations);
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