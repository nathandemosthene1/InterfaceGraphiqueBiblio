package vue;

import com.atoudeft.serveur.Serveur;
import gestionnaireBibliotheque.GestionnaireBibliotheque;
import gestionnaireBibliotheque.TypeUtilisateur;
import gestionnaireBibliotheque.Utilisateur;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.*;

public class PanneauUtilisateurs extends JPanel {
    private final GestionnaireBibliotheque gestionnaireBibliotheque;
    private ComposantTable tableUtilisateurs;
    private List<Utilisateur> utilisateursAffiches;
    private DefaultTableModel defaultTableModelUtilisateur;
    private String[] nomsColonnes = {"Id", "Nom", "Type", "Authentifier"};

    public PanneauUtilisateurs(GestionnaireBibliotheque gestionnaireBibliotheque) {
        this.gestionnaireBibliotheque = gestionnaireBibliotheque;
        this.utilisateursAffiches = new ArrayList<>();
        this.tableUtilisateurs = new ComposantTable("Tableau Utilisateurs", 400,600,nomsColonnes);
        this.add(tableUtilisateurs);
        this.defaultTableModelUtilisateur = new DefaultTableModel(0, nomsColonnes.length);
        this.defaultTableModelUtilisateur.setColumnIdentifiers(nomsColonnes);
        this.initialiserTableau();
    }

    public void initialiserTableau(){
        utilisateursAffiches.clear();
        defaultTableModelUtilisateur.setRowCount(0);
        Vector<Vector<String>> donnees = new Vector<>();
        Map<Integer, Utilisateur> utilisateursBase = gestionnaireBibliotheque.getUtilisateurs();
        for (Utilisateur utilisateur : utilisateursBase.values()) {
            utilisateursAffiches.add(utilisateur);
            Vector<String> lignes = new Vector<>();
            lignes.add(String.valueOf(utilisateur.getId()));
            lignes.add(utilisateur.getNom());
            lignes.add(String.valueOf(utilisateur.getTypeUtilisateur()));
            // Vérifier si connecté
            boolean estConnecter = gestionnaireBibliotheque.getUtilisateursAuthentifies().containsKey(utilisateur.getId());
            lignes.add(estConnecter ? "Oui" : "Non"); // Ex de boolean en string pris https://developer.mozilla.org/en-US/docs/Web/JavaScript/Reference/Operators/Conditional_operator
            donnees.add(lignes);
        }
        tableUtilisateurs.mettreAJour(donnees); //Prend tout les donnés et l'initialize
    }
}
