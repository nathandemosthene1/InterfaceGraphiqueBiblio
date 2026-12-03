/*
 * ================================================================
 * CODE FOURNI - INF111
 * Noyau client-serveur
 *
 * Auteur original : Professeur Abdelmoumene  Toudeft
 *
 * Ce fichier fait partie du noyau client-serveur fourni aux etudiants.
 * Le code de communication est deja fonctionnel et ne doit pas etre
 * modifie, sauf indication contraire dans l'enonce du travail pratique.
 * ================================================================
 */

package com.demo;

import com.atoudeft.serveur.Config;
import com.atoudeft.serveur.Serveur;
import gestionnaireBibliotheque.GestionnaireBibliotheque;
import vue.MiniServeurBibliothequeUI;

import javax.swing.*;
import java.util.Scanner;

/**
 * Programme simple de demonstration d'un serveur. Le programme demarre un serveur qui se met a ecouter
 * l'arrivee de connexions.
 *
 * @author Abdelmoumene Toudeft (Abdelmoumene.Toudeft@etsmtl.ca)
 * @version 1.0
 * @since 2023-09-01
 */
public class Main {
    /**
     * Methode principale du programme.
     *
     * @param args Arguments du programme
     */
    public static void main(String[] args) {

        Scanner clavier = new Scanner(System.in);
        String saisie;

        // TP2 : un seul gestionnaire, partage par la fenetre et le serveur
        final GestionnaireBibliotheque gestionnaireBibliotheque = new GestionnaireBibliotheque();

        // TP2 : la fenetre principale est affichee dans le thread EDT
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new MiniServeurBibliothequeUI(gestionnaireBibliotheque).setVisible(true);
            }
        });

        Serveur serveur = new Serveur(Config.PORT_SERVEUR, gestionnaireBibliotheque);
        if (serveur.demarrer()) {
            System.out.println("Serveur demarre et a l'ecoute.");
            System.out.println("Saisissez EXIT pour arreter le serveur.");
            saisie = clavier.nextLine();
            while (!"EXIT".equals(saisie)) {
                System.out.println("??? Saisissez EXIT pour arreter le serveur.");
                saisie = clavier.nextLine();
            }
        }

        serveur.arreter();
    }
}