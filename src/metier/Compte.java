package metier;

import java.io.Serializable;
import java.util.Date;

public class Compte implements Serializable {
    private int code;
    private double solde;
    private Date dateCreation;

    public Compte(int code, double solde) {
        this.code = code;
        this.solde = solde;
        this.dateCreation = new Date(); // date de création automatique
    }

    // Getters et setters
    public int getCode() { return code; }
    public double getSolde() { return solde; }
    public Date getDateCreation() { return dateCreation; }

    public void setSolde(double solde) { this.solde = solde; }

    @Override
    public String toString() {
        return "Compte{" +
                "code=" + code +
                ", solde=" + solde +
                ", dateCreation=" + dateCreation +
                '}';
    }
}

