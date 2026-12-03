package vue;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.MouseListener;
import java.util.Vector;

public class ComposantTable extends JPanel {
    private JTable table;
    private String[] nomsColonnes;
    private DefaultTableModel defaultTableModel;
    private JScrollPane scrollPane;

    public ComposantTable(String titre, int largeur, int hauteur, String[] nomsColonnes) {
        this.nomsColonnes = nomsColonnes;
        this.defaultTableModel = new DefaultTableModel(0, nomsColonnes.length);
        this.defaultTableModel.setColumnIdentifiers(nomsColonnes); //Donne les colonnes la valeur de nomColonnes
        this.table = new JTable(this.defaultTableModel);
        this.table.setFont(Config.fonte);
        JLabel label = new JLabel();
        label.setText(titre);
        scrollPane = new JScrollPane(this.table);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        this.add(label);
        this.add(scrollPane);
        table.setDefaultEditor(Object.class, null); // Non editable Source - https://stackoverflow.com/a/36356371
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); //Permet seulement selectionnement d'une ligne
        table.getTableHeader().setReorderingAllowed(false);
        this.setLayout(new java.awt.BorderLayout());
        this.add(label, java.awt.BorderLayout.NORTH);
        this.add(scrollPane, java.awt.BorderLayout.CENTER);
        this.setPreferredSize(new java.awt.Dimension(largeur, hauteur));
    }

    public void enregistrerEcouteur(MouseListener ml){
        ComposantTable.this.table.addMouseListener(ml);
    }
    public int ligneSelectionnee(){
        return table.getSelectedRow();
    }
    public void mettreAJour(Vector<Vector<String>> donnees){
        defaultTableModel.setRowCount(0);
        for (Vector<String> ligneData : donnees) { //(First google search) https://docs.oracle.com/javase/tutorial/uiswing/components/table.html
            defaultTableModel.addRow(ligneData);
        }
    }
}