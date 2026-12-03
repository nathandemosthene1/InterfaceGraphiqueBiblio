/*
 * ================================================================
 * CODE FOURNI - INF111
 * Noyau client-serveur
 *
 * Auteur original : Professeur Abdelmoumene (Moumene) Toudeft
 * Mise a jour par : Asma Bellili
 * Date de mise a jour : 2026-05-13
 *
 * Ce fichier fait partie du noyau client-serveur fourni aux etudiants.
 * Le code de communication est deja fonctionnel et ne doit pas etre
 * modifie, sauf indication contraire dans l'enonce du travail pratique.
 * ================================================================
 */

package com.atoudeft.serveur;

import com.atoudeft.commun.evenement.Evenement;
import com.atoudeft.commun.evenement.GestionnaireEvenement;
import com.atoudeft.commun.net.Connexion;
import gestionnaireBibliotheque.GestionnaireBibliotheque;

/**
 * Cette classe represente un gestionnaire d'evenement d'un serveur. Lorsqu'un serveur recoit un texte d'un client,
 * il cree un evenement a partir du texte recu et alerte ce gestionnaire qui reagit en gerant l'evenement.
 *
 * @author Abdelmoumene Toudeft (Abdelmoumene.Toudeft@etsmtl.ca)
 * @version 1.0
 * @since 2023-09-01
 */
public class GestionnaireEvenementServeur implements GestionnaireEvenement {
    private Serveur serveur;
    private GestionnaireBibliotheque gestionnaireBibliotheque;

    /**
     * Construit un gestionnaire d'evenements pour un serveur.
     *
     * @param serveur Serveur Le serveur pour lequel ce gestionnaire gere des evenements
     * @param gestionnaireBibliotheque le gestionnaire partage avec l'interface graphique
     */
    // TP2 : le gestionnaire est recu en parametre (partage avec l'interface)
    public GestionnaireEvenementServeur(Serveur serveur, GestionnaireBibliotheque gestionnaireBibliotheque) {
        this.serveur = serveur;
        this.gestionnaireBibliotheque = gestionnaireBibliotheque;
    }

    /**
     * Methode de gestion d'evenements. Cette methode contiendra le code qui gere les reponses obtenues d'un client.
     *
     * @param evenement L'evenement a gerer.
     */
    @Override
    public void traiter(Evenement evenement) {
        Object source = evenement.getSource();
        Connexion cnx;
        String reponse;

        if (source instanceof Connexion) {
            cnx = (Connexion) source;

            System.out.println("SERVEUR: Recu : " + evenement.getType() + " " + evenement.getArgument());

            int idConnexion = System.identityHashCode(cnx);
            String typeCommande = evenement.getType();
            String argument = evenement.getArgument();

            reponse = gestionnaireBibliotheque.traiterCommande(idConnexion, typeCommande, argument);

            cnx.envoyer(reponse);

            if ("END".equals(reponse)) {
                cnx.close();
            }
        }
    }
}