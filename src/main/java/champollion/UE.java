package champollion;

import java.util.ArrayList;
import java.util.List;

public class UE {
    private final String myIntitule;
    private int heuresCM;
    private int heuresTD;
    private int heuresTP;
    private List<Intervention> seancesPlanifiees = new ArrayList<>();

    public UE(String myIntitule){
        this(myIntitule, 0, 0, 0);
    }

    public UE(String intitule, int heureCM, int heuresTD, int heuresTP) {
        myIntitule = intitule;
        this.heuresCM=heureCM;
        this.heuresTD=heuresTD;
        this.heuresTP=heuresTP;
    }

    public String getIntitule() {
        return myIntitule;
    }

    public int getHeuresCM() {
        return heuresCM;
    }

    public int getHeuresTD() {
        return heuresTD;
    }

    public int getHeuresTP() {
        return heuresTP;
    }

    public List<Intervention> getSeancesPlanifiees() {
        return seancesPlanifiees;
    }

    // méthode ajouteSeance(Intervention inter) : permet d'ajouter une séan

    public void ajouteSeance(Intervention inter) {
        seancesPlanifiees.add(inter);
    }
}
