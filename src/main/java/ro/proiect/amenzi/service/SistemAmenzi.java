package main.java.ro.proiect.amenzi.service;

import main.java.ro.proiect.amenzi.model.*;
import java.util.ArrayList;
import java.util.List;

public class SistemAmenzi {
    private List<Vehicul> vehicule;
    private List<Amenda> amenzi;
    private List<Contravenient> contravenienti;
    private List<Contestatie> contestatii;
    private double cuantumPunctAmenda;

    public SistemAmenzi() {
        this.vehicule = new ArrayList<>();
        this.amenzi = new ArrayList<>();
        this.contravenienti = new ArrayList<>();
        this.contestatii = new ArrayList<>();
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

    public boolean modificaContravenient(String cnp, String numeNou, String prenumeNou, String adresaNoua) {
        Contravenient c = cautaContravenient(cnp);
        if (c != null) {
            c.setNume(numeNou);
            c.setPrenume(prenumeNou);
            c.setAdresa(adresaNoua);
            return true;
        }
        return false;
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

    public boolean inregistreazaAmenda(Amenda a, Contravenient c) {
        if (a == null || c == null) return false;

        this.amenzi.add(a);
        c.getListaAmenzi().add(a);

        return true;
    }

    public boolean asociazaVehiculContravenient(Vehicul v, Contravenient c) {
        if (v == null || c == null) return false;

        this.vehicule.add(v);
        c.getListaVehicule().add(v);

        return true;
    }

    public boolean procesarePlata(Plata p, Amenda a) {
        if (p == null || a == null) {
            System.out.println("Eroare: Datele pentru plata sau amenda sunt invalide.");
            return false;
        }

        double sumaPlatita = p.getSumaAchitata();
        double sumaRamasa = a.getSumaDePlata();

        System.out.println("Se proceseaza plata in valoare de " + sumaPlatita + " RON pentru amenda ID: " + a.getIdAmenda());

        if (sumaPlatita <= 0) {
            System.out.println("Eroare: Suma achitata trebuie sa fie pozitiva.");
            return false;
        }

        if (sumaPlatita >= sumaRamasa) {
            a.setSumaDePlata(0);
            a.setStatus("PLATIT");
            System.out.println("Amenda a fost achitata integral. Status actualizat: PLATIT.");

            if (sumaPlatita > sumaRamasa) {
                double rest = sumaPlatita - sumaRamasa;
                System.out.println("Atentie: S-a platit in plus. Rest de returnat: " + rest + " RON.");
            }
        } else {
            // Plata partiala
            double nouaSumaRamasa = sumaRamasa - sumaPlatita;
            a.setSumaDePlata(nouaSumaRamasa);
            a.setStatus("PLATIT_PARTIAL");
            System.out.println("Plata partiala procesata. Suma ramasa de plata: " + nouaSumaRamasa + " RON.");
        }

        return true;
    }

    // GESTIONARE CONTESTATII

    public void inregistreazaContestatie(Contestatie c) {
        this.contestatii.add(c);
    }

    public List<Contestatie> getToateContestatiile() {
        return contestatii;
    }

    public Contestatie cautaContestatieDupaId(int id) {
        for (Contestatie c : contestatii) {
            if (c.getIdContestatie() == id) return c;
        }
        return null;
    }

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