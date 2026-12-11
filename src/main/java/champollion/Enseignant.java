package champollion;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Un enseignant est caractérisé par les informations suivantes : son nom, son adresse email, et son service prévu,
 * et son emploi du temps.
 */
public class Enseignant extends Personne {

    private final Map<UE, ServicePrevu> enseignements = new HashMap<>();
    private final List<Intervention> interventionsPlanifiees = new ArrayList<>();

    public Enseignant(String nom, String email) {
        super(nom, email);
    }

    private double equivalentTD(ServicePrevu sp) {
        return sp.getVolumeCM() * 1.5 + sp.getVolumeTD() + sp.getVolumeTP() * 0.75;
    }

    public List<Intervention> getInterventionsPlanifiees() {
        return interventionsPlanifiees;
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
        double total = 0;
        for (ServicePrevu sp : enseignements.values()) {
            total += equivalentTD(sp);
        }
        return (int) Math.round(total);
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
        ServicePrevu sp = enseignements.get(ue);
        if (sp == null) {
            return 0;
        }
        return (int) Math.round(equivalentTD(sp));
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
        ServicePrevu sp = enseignements.get(ue);
        if (sp == null) {
            sp = new ServicePrevu(0, 0, 0);
            enseignements.put(ue, sp);
        }
        sp.ajoute(volumeCM, volumeTD, volumeTP);
    }

    public boolean enSousService() {
        return heuresPrevues() < 192;
    }

    public void ajouteIntervention(Intervention inter) {
        if (inter.getIntervenant() != this) {
            throw new IllegalArgumentException("Cet enseignant n'est pas l'intervenant de cette intervention");
        }
        if (inter.getDuree() > resteAPlanifier(inter.getMatiere(), inter.getType())) {
            throw new IllegalArgumentException("L'intervention dépasse le service prévu");
        }
        interventionsPlanifiees.add(inter);
        inter.getMatiere().ajouteSeance(inter);
        inter.getLieu().ajouteOccupation(inter);
    }

    public int resteAPlanifier(UE ue, TypeIntervention type) {
        int prevu = 0;
        ServicePrevu sp = enseignements.get(ue);
        if (sp != null) {
            prevu = sp.getVolume(type);
        }
        int planifie = 0;
        for (Intervention i : interventionsPlanifiees) {
            if (i.getMatiere() == ue && i.getType() == type && !i.isAnnulee()) {
                planifie += i.getDuree();
            }
        }
        return prevu - planifie;
    }

}
