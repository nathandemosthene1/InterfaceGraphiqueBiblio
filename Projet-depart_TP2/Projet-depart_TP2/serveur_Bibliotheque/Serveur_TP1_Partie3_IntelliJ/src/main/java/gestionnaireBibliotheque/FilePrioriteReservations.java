package gestionnaireBibliotheque;

import java.util.Iterator;
import java.util.PriorityQueue;

public class FilePrioriteReservations implements Iterable<Reservation> {
    private PriorityQueue<Reservation> reservations;

    public FilePrioriteReservations() {
        reservations = new PriorityQueue<>();
    }

    @Override
    public Iterator<Reservation> iterator() {
        return reservations.iterator();
    }

    public boolean ajouter(Reservation reservation) {
        return reservations.add(reservation);
    }

    public Reservation retirer() {
        return reservations.poll();
    }

    public Reservation consulter() {
        return reservations.peek();
    }

    public boolean estVide() {
        return reservations.isEmpty();
    }

    public int taille() {
        return reservations.size();
    }


    public boolean contientReservationEnAttentePourLivre(int idLivre) {
        for (Reservation reservation : reservations) {
            if (reservation.getLivre().getId() == idLivre
                    && reservation.getStatut() == StatutReservation.EN_ATTENTE) {
                return true;
            }
        }
        return false;
    }

    public int nombreReservationsEnAttente() {
        int compteur = 0;
        for (Reservation reservation : reservations) {
            if (reservation.getStatut() == StatutReservation.EN_ATTENTE) {
                compteur++;
            }
        }
        return compteur;
    }

    public Reservation retirerPourLivre(int idLivre) {
        Reservation reservationPrioritaire = null;

        for (Reservation reservation : reservations) {
            if (reservation.getLivre().getId() == idLivre
                    && reservation.getStatut() == StatutReservation.EN_ATTENTE) {

                if (reservationPrioritaire == null
                        || reservation.compareTo(reservationPrioritaire) < 0) {
                    reservationPrioritaire = reservation;
                }
            }
        }

        if (reservationPrioritaire != null) {
            reservations.remove(reservationPrioritaire);
        }

        return reservationPrioritaire;
    }


    @Override
    public String toString() {
        String resultat = "";
        for (Reservation reservation : reservations) {
            resultat += reservation + "\n";
        }
        return resultat;
    }
}