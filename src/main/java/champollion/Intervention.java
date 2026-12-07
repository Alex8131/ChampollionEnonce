package champollion;

import java.util.Date; // À remplacer par LocalDate ou LocalDateTime si votre squelette utilise java.time

public class Intervention {
    private Date debut;
    private int duree;
    private boolean annulee = false;
    private int heureDebut;

    private final Salle lieu;
    private final UE matiere;
    private final Enseignant intervenant;
    private TypeIntervention type;

    public Intervention(Date debut, int duree, int heureDebut, Salle lieu, UE matiere, Enseignant intervenant, TypeIntervention type) {
        this.debut = debut;
        this.duree = duree;
        this.heureDebut = heureDebut;
        this.lieu = lieu;
        this.matiere = matiere;
        this.intervenant = intervenant;
        this.type = type;
    }
}