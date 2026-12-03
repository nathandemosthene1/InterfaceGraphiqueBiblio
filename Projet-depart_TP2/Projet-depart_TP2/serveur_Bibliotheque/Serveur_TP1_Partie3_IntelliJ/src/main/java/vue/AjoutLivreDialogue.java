package vue;

import controleur.EcouteurAjoutLivre;
import gestionnaireBibliotheque.GestionnaireBibliotheque;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class AjoutLivreDialogue extends JDialog {
    private GestionnaireBibliotheque gestionnaireBibliotheque;
    private JTextField txtTitre;
    private JTextField txtAuteur;
    private JTextField txtCategorie;
    private JButton btnAjouter;
    private JButton btnAnnuler;

    public AjoutLivreDialogue(JFrame proprietaire, GestionnaireBibliotheque gestionnaireBibliotheque) {
        super(proprietaire, "Ajouter un livre", true); // true : fenetre modale
        this.gestionnaireBibliotheque = gestionnaireBibliotheque;

        initialiserComposants();

        this.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        this.pack();
        this.setLocationRelativeTo(proprietaire);
    }

    private void initialiserComposants() {
        // Centre : formulaire en grille
        txtTitre = new JTextField(20);
        txtAuteur = new JTextField(20);
        txtCategorie = new JTextField(20);
        JPanel formulaire = new JPanel(new GridLayout(3, 2, 10, 5));
        formulaire.add(new JLabel("Titre"));
        formulaire.add(txtTitre);
        formulaire.add(new JLabel("Auteur"));
        formulaire.add(txtAuteur);
        formulaire.add(new JLabel("Categorie"));
        formulaire.add(txtCategorie);

        btnAjouter = new JButton("Ajouter");
        btnAnnuler = new JButton("Annuler");
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        actions.add(btnAjouter);
        actions.add(btnAnnuler);

        btnAjouter.addActionListener(new EcouteurAjoutLivre(this));


        btnAnnuler.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                dispose();
            }
        });

        this.setLayout(new BorderLayout());
        this.add(formulaire, BorderLayout.CENTER);
        this.add(actions, BorderLayout.SOUTH);
    }

    public JTextField getTxtTitre() {
        return txtTitre;
    }

    public JTextField getTxtAuteur() {
        return txtAuteur;
    }

    public JTextField getTxtCategorie() {
        return txtCategorie;
    }

    public GestionnaireBibliotheque getGestionnaireBibliotheque() {
        return gestionnaireBibliotheque;
    }
}