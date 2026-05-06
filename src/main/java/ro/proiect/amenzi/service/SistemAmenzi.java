package main.java.ro.proiect.amenzi.service;

import main.java.ro.proiect.amenzi.model.*;
import java.util.ArrayList;
import java.util.List;

public class SistemAmenzi {
    private List<Vehicul> vehicule;
    private List<Amenda> amenzi;
    private List<Contravenient> contravenienti;
    private double cuantumPunctAmenda;

    public SistemAmenzi() {
        this.vehicule = new ArrayList<>();
        this.amenzi = new ArrayList<>();
        this.contravenienti = new ArrayList<>();
        this.cuantumPunctAmenda = 165.0;
    }

    // --- GESTIONARE CONTRAVENIENTI ---

    public Contravenient cautaContravenient(String cnp) {
        for (Contravenient c : contravenienti) {
            if (c.getCnp().equals(cnp)) return c;
        }
        return null;
    }

    public boolean adaugaContravenient(Contravenient c) {
        if (c == null || cautaContravenient(c.getCnp()) != null) {
            return false;
        }
        return contravenienti.add(c);
    }

    public boolean stergeContravenient(String cnp) {
        return contravenienti.removeIf(c -> c.getCnp().equals(cnp));
    }

    // --- GESTIONARE AMENZI ---

    public boolean actualizareSumaAmenda(String cnp, int idAmenda, double sumaNoua) {
        Contravenient c = cautaContravenient(cnp);
        if (c == null) return false;

        for (Amenda a : c.getListaAmenzi()) {
            if (a.getIdAmenda() == idAmenda) {
                a.setSumaDePlata(sumaNoua);
                return true;
            }
        }
        return false;
    }

    // --- METODE UTILITARE ---

    public List<Amenda> getToateAmenzile() {
        return amenzi;
    }

    public List<Contravenient> getContravenienti() {
        return contravenienti;
    }

    public void inregistreazaAmendaGlobal(Amenda a) {
        this.amenzi.add(a);
    }

    public double getCuantumPunctAmenda() {
        return cuantumPunctAmenda;
    }

    public void setCuantumPunctAmenda(double cuantumPunctAmenda) {
        this.cuantumPunctAmenda = cuantumPunctAmenda;
    }
}