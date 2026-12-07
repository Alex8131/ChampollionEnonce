package champollion;

import java.util.ArrayList;
import java.util.List;

/**
 * Un enseignant est caractérisé par les informations suivantes : son nom, son adresse email, et son service prévu,
 * et son emploi du temps.
 */
public class Enseignant extends Personne {
    private List<ServicePrevu> servicesPrevus = new ArrayList<>();
    private List<Intervention> interventionsPlanifiees = new ArrayList<>();


    public Enseignant(String nom, String email) {
        super(nom, email);
    }

    /**
     * Calcule le nombre total d'heures prévues pour cet enseignant en "heures équivalent TD" Pour le calcul : 1 heure
     * de cours magistral vaut 1,5 h "équivalent TD" 1 heure de TD vaut 1h "équivalent TD" 1 heure de TP vaut 0,75h
     * "équivalent TD"
     *
     * @return le nombre total d'heures "équivalent TD" prévues pour cet enseignant, arrondi à l'entier le plus proche
     *
     */
    public int heuresPrevues() {
       double totalEquivalentTD = 0.0;

    for (ServicePrevu service : servicesPrevus) {
        totalEquivalentTD += service.getVolumeCM() * 1.5
                           + service.getVolumeTD() * 1.0
                           + service.getVolumeTP() * 0.75;
    }

    return (int) Math.round(totalEquivalentTD);
    }

    /**
     * Calcule le nombre total d'heures prévues pour cet enseignant dans l'UE spécifiée en "heures équivalent TD" Pour
     * le calcul : 1 heure de cours magistral vaut 1,5 h "équivalent TD" 1 heure de TD vaut 1h "équivalent TD" 1 heure
     * de TP vaut 0,75h "équivalent TD"
     *
     * @param ue l'UE concernée
     * @return le nombre total d'heures "équivalent TD" prévues pour cet enseignant, arrondi à l'entier le plus proche
     *
     */
    public int heuresPrevuesPourUE(UE ue) {
        double totalEquivalentTD = 0.0;

        for (ServicePrevu service : servicesPrevus) {
            if (ue.equals(service.getUe())) {
                totalEquivalentTD += service.getVolumeCM() * 1.5
                                    + service.getVolumeTD() * 1.0
                                    + service.getVolumeTP() * 0.75;
            }
        }

        return (int) Math.round(totalEquivalentTD);
    }

    /**
     * Ajoute un enseignement au service prévu pour cet enseignant
     *
     * @param ue l'UE concernée
     * @param volumeCM le volume d'heures de cours magistral
     * @param volumeTD le volume d'heures de TD
     * @param volumeTP le volume d'heures de TP
     */
    public void ajouteEnseignement(UE ue, int volumeCM, int volumeTD, int volumeTP) {
       servicesPrevus.add(new ServicePrevu(this, ue, volumeCM, volumeTD, volumeTP));
    }
    public int resteAPlanifier(UE ue, TypeIntervention type) {
        if (ue == null || type == null) {
            return 0;
        }

        int volumePrevu = 0;
        for (ServicePrevu service : servicesPrevus) {
            if (ue.equals(service.getUe())) {
                switch (type) {
                    case CM -> volumePrevu += service.getVolumeCM();
                    case TD -> volumePrevu += service.getVolumeTD();
                    case TP -> volumePrevu += service.getVolumeTP();
                }
            }
        }

        int dejaPlanifie = 0;
        for (Intervention inter : interventionsPlanifiees) {
            if (!inter.isAnnulee()
                && ue.equals(inter.getMatiere())
                && type == inter.getType()) {
                dejaPlanifie += inter.getDuree();
            }
        }

        return volumePrevu - dejaPlanifie;
    }
    public void ajouteIntervention(Intervention inter) {
        if (inter == null) {
            throw new IllegalArgumentException("L'intervention ne peut pas être nulle.");
        }

        int reste = resteAPlanifier(inter.getMatiere(), inter.getType());
        if (inter.getDuree() > reste) {
            throw new IllegalArgumentException(
                "Dépassement du service prévu : reste " + reste + "h, demandé " + inter.getDuree() + "h."
            );
        }

        interventionsPlanifiees.add(inter);
    }

}
