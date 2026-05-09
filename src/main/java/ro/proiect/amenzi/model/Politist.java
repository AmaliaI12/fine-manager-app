package main.java.ro.proiect.amenzi.model;

import main.java.ro.proiect.amenzi.service.SistemAmenzi;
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

    // Getteri
    public Integer getCodPolitist() { return codPolitist; }
    public String getSectie() { return sectie; }
    public String getGrad() { return grad; }
    public void setSectie(String s) { this.sectie = s; }
    public void setGrad(String g) { this.grad = g; }


    public Contravenient cautaContravenient(String cnp, SistemAmenzi sistem) {
        return sistem.cautaContravenient(cnp);
    }

    public boolean emiteAmenda(Amenda a, Contravenient c, SistemAmenzi sistem) {
        // Adaugam verificarea pentru obiect null
        if (a == null) {
            System.out.println("Eroare: Nu se poate emite o amenda invalida (obiect null).");
            return false;
        }

        a.setCodPolitist(this.codPolitist);
        return sistem.inregistreazaAmenda(a, c);
    }

    public List<Amenda> vizualizareIstoric(String cnp, SistemAmenzi sistem) {
        Contravenient c = sistem.cautaContravenient(cnp);
        return (c != null) ? c.getListaAmenzi() : null;
    }

    public boolean inregistrareVehicul(Vehicul v, Contravenient c, SistemAmenzi sistem) {
        return sistem.asociazaVehiculContravenient(v, c);
    }
}