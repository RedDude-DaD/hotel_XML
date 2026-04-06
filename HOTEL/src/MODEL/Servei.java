package MODEL;

import static CONTROLLER.fileXML.*;

/**
 * @author radum
 */
public class Servei {

    private String nom;
    private double preu;

    public Servei(String nomP, double preuP) {
        this.nom = nomP;
        this.preu = preuP;
        if (!doesServiceExistX(nomP)) {
            addServeiX(nomP, preuP);
        }
    }

    public String getNom() {
        return nom;
    }

    public double getPreu() {
        return preu;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPreu(double preu) {
        this.preu = preu;
    }

    public String showData() {
        return "nom: " + nom + ", preu: " + preu + " euros. ";
    }

    public String listService() {
        return nom + " " + preu + " euros";
    }

}
