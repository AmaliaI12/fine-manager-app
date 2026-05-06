package main.java.ro.proiect.amenzi.model;

import java.util.ArrayList;
import java.util.List;

public class Politist extends Utilizator {

    private Integer codPolitist;
    private String sectie;
    private String grad;

    public Politist(Integer id, String email, String parola, Integer codPolitist, String sectie, String grad) {
        super(id, email, parola);
        this.codPolitist = codPolitist;
        this.sectie = sectie;
        this.grad = grad;
    }

    public Integer getCodPolitist() {
        return codPolitist;
    }

    public void setCodPolitist(Integer codPolitist) {
        this.codPolitist = codPolitist;
    }

    public String getSectie() {
        return sectie;
    }

    public void setSectie(String sectie) {
        this.sectie = sectie;
    }

    public String getGrad() {
        return grad;
    }

    public void setGrad(String grad) {
        this.grad = grad;
    }


    public Contravenient cautaContravenient(String cnp) {
        return null;
    }

    public boolean emitereAmenda(Amenda a) {
        a.setCodPolitist(this.codPolitist);
        System.out.println("Amenda a fost emisa de politistul: " + this.codPolitist);
        return true;
    }

    public List<Amenda> vizualizareIstoric(String cnp) {
        return new ArrayList<>();
    }

    public boolean inregistrareVehicul(Vehicul v) {
        return true;
    }
}