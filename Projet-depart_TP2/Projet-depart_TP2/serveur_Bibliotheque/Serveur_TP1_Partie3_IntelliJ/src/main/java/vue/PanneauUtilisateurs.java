package vue;

import gestionnaireBibliotheque.GestionnaireBibliotheque;
import gestionnaireBibliotheque.Utilisateur;
import observer.Observable;
import observer.Observateur;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Vector;

public class PanneauUtilisateurs extends JPanel implements Observateur {
    private static final String[] COLONNES = {"Id", "Nom", "Type", "Authentifie"};

    private final GestionnaireBibliotheque gestionnaireBibliotheque;
    private ComposantTable tableUtilisateurs;
    private List<Utilisateur> utilisateursAffiches;

    public PanneauUtilisateurs(GestionnaireBibliotheque gestionnaireBibliotheque) {
        this.gestionnaireBibliotheque = gestionnaireBibliotheque;
        this.utilisateursAffiches = new ArrayList<>();
        this.tableUtilisateurs = new ComposantTable("Liste des utilisateurs", 480, 380, COLONNES);

        this.setLayout(new BorderLayout());
        this.add(tableUtilisateurs, BorderLayout.CENTER);

        mettreAJour();
        gestionnaireBibliotheque.ajouterObservateur(this);
    }

    public void mettreAJour() {
        Map<Integer, Utilisateur> utilisateurs = gestionnaireBibliotheque.getUtilisateurs();

        List<Integer> ids = new ArrayList<>(utilisateurs.keySet());
        Collections.sort(ids);

        utilisateursAffiches = new ArrayList<>();
        Vector<Vector<String>> donnees = new Vector<>();

        for (int id : ids) {
            Utilisateur utilisateur = utilisateurs.get(id);
            utilisateursAffiches.add(utilisateur);

            String authentifie = "Non";
            if (gestionnaireBibliotheque.estAuthentifie(utilisateur)) {
                authentifie = "Oui";
            }

            Vector<String> ligne = new Vector<>();
            ligne.add(String.valueOf(utilisateur.getId()));
            ligne.add(utilisateur.getNom());
            ligne.add(utilisateur.getTypeUtilisateur().toString());
            ligne.add(authentifie);
            donnees.add(ligne);
        }

        tableUtilisateurs.mettreAJour(donnees);
    }

    public int ligneSelectionnee() {
        return tableUtilisateurs.ligneSelectionnee();
    }

    public Utilisateur getUtilisateurAffiche(int ligne) {
        if (ligne < 0 || ligne >= utilisateursAffiches.size()) {
            return null;
        }
        return utilisateursAffiches.get(ligne);
    }

    public GestionnaireBibliotheque getGestionnaireBibliotheque() {
        return gestionnaireBibliotheque;
    }

    public void enregistrerEcouteur(MouseListener ml) {
        tableUtilisateurs.enregistrerEcouteur(ml);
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