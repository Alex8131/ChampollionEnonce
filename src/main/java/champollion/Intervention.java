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
    public Date getDebut() {
        return debut;
    }

    public void setDebut(Date debut) {
        this.debut = debut;
    }

    public int getDuree() {
        return duree;
    }

    public void setDuree(int duree) {
        this.duree = duree;
    }

    public boolean isAnnulee() {
        return annulee;
    }

    public void setAnnulee(boolean annulee) {
        this.annulee = annulee;
    }

    public int getHeureDebut() {
        return heureDebut;
    }

    public void setHeureDebut(int heureDebut) {
        this.heureDebut = heureDebut;
    }

    public TypeIntervention getType() {
        return type;
    }

    public void setType(TypeIntervention type) {
        this.type = type;
    }

    // Getters uniquement pour les associations {readOnly}
    public Salle getLieu() {
        return lieu;
    }

    public UE getMatiere() {
        return matiere;
    }

    public Enseignant getIntervenant() {
        return intervenant;
    }
}
