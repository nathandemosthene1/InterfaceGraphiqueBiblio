package observer;

import java.util.ArrayList;
import java.util.List;

public class Observable {
    private final List<Observateur> observateurs = new ArrayList<>();

    public void ajouterObservateur(Observateur observateur) {
        if (observateur != null && !observateurs.contains(observateur)) {
            observateurs.add(observateur);
        }
    }

    public void enleverObservateur(Observateur observateur) {
        observateurs.remove(observateur);
    }

    public void notifierObservateurs() {
        List<Observateur> copie = new ArrayList<>(observateurs);
        for (Observateur observateur : copie) {
            observateur.seMettreAJour(this);
        }
    }
}