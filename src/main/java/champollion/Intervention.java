package champollion;

import java.util.Date;

public class Intervention {
    private Date debut;
    private int duree;
    private boolean annulee = false;
    private int heureDebut;
    private TypeIntervention type;
    private Salle lieu;
    private UE matiere;
    private Enseignant intervenant;

    public Intervention(Enseignant intervenant, UE matiere, Salle lieu, TypeIntervention type, Date debut, int heureDebut, int duree) {
        this.intervenant = intervenant;
        this.matiere = matiere;
        this.lieu = lieu;
        this.type = type;
        this.debut = debut;
        this.heureDebut = heureDebut;
        this.duree = duree;
    }


    //getter

    public Enseignant getIntervenant() {
        return intervenant;
    }

    public UE getMatiere() {
        return matiere;
    }

    public Salle getLieu() {
        return lieu;
    }

    public TypeIntervention getType() {
        return type;
    }

    public int getHeureDebut() {
        return heureDebut;
    }

    public boolean isAnnulee() {
        return annulee;
    }

    public int getDuree() {
        return duree;
    }

    public Date getDebut() {
        return debut;
    }


    //setter

    public void setAnnulee(boolean annulee) {
        this.annulee = annulee;
    }
}
