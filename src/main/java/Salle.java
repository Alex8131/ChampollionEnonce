import java.util.ArrayList;
import java.util.List;

import champollion.Intervention;

public class Salle {
    private String intitule;
    private int capacite;
    private List<Intervention> occupations = new ArrayList<>();

    public Salle(String intitule, int capacite) {
        this.intitule = intitule;
        this.capacite = capacite;
    }
}
