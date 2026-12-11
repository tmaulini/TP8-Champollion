package champollion;

public class ServicePrevu {
    private int volumeCM;
    private int volumeTD;
    private int volumeTP;

    public ServicePrevu(int volumeCM, int volumeTD, int volumeTP) {
        this.volumeCM = volumeCM;
        this.volumeTD = volumeTD;
        this.volumeTP = volumeTP;
    }


    //getter

    public int getVolumeCM() {
        return volumeCM;
    }

    public int getVolumeTD() {
        return volumeTD;
    }

    public int getVolumeTP() {
        return volumeTP;
    }

    // méthode ajoute() : ajoute volume horaire aux services prévus

    public void ajoute(int cm, int td, int tp) {
        volumeCM += cm;
        volumeTD += td;
        volumeTP += tp;
    }

    // méthode : retourne le volume horaire en fonction du type d'intervention donné
    public int getVolume(TypeIntervention type) {
        if (type == TypeIntervention.CM) {
            return volumeCM;
        }
        if (type == TypeIntervention.TD) {
            return volumeTD;
        }
        return volumeTP;
    }
}
