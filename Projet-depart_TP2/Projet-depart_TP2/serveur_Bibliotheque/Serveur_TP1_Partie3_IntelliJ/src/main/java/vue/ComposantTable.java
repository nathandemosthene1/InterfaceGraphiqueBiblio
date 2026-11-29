package vue;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.MouseListener;
import java.util.Vector;

public class ComposantTable extends JPanel {
    private JTable table;
    private String[] nomsColonnes;

    public ComposantTable(String titre, int largeur, int hauteur, String[] nomsColonnes) {
        this.nomsColonnes = nomsColonnes;
        this.table = new JTable();
        this.table.setFont(Config.fonte);
        table.setDefaultEditor(Object.class, null); // Non editable Source - https://stackoverflow.com/a/36356371

        // À compléter
    }
    //DefaultTableModel defaultTableModel = new DefaultTableModel();

    private void configurationTable(){
        JFrame frame = new JFrame("");
        //frame.setTitle(ComposantTable.title);
    }

    // Compléter l’implémentation de la classe
    public void enregistrerEcouteur(MouseListener ml){

    }
    public int ligneSelectionnee(){

        return 0;
    }
    public void mettreAJour(Vector<Vector<String>> donnees){

    }
}