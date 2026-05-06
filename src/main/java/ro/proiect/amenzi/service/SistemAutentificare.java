package main.java.ro.proiect.amenzi.service;

import main.java.ro.proiect.amenzi.model.Administrator;
import main.java.ro.proiect.amenzi.model.Politist;
import main.java.ro.proiect.amenzi.model.Utilizator;

import java.util.ArrayList;
import java.util.List;

public class SistemAutentificare {

    private List<Utilizator> utilizatori;

    public SistemAutentificare() {
        this.utilizatori = new ArrayList<>();
        incarcaDateDeTest();
    }

    public List<Utilizator> getUtilizatori() {
        return utilizatori;
    }

    public void setUtilizatori(List<Utilizator> utilizatori) {
        this.utilizatori = utilizatori;
    }

    public void adaugaUtilizator(Utilizator u) {
        if (u != null) {
            utilizatori.add(u);
            System.out.println("Utilizator adaugat cu succes.");
        }
    }

    public boolean stergePolitist(Integer codPolitist) {
        return utilizatori.removeIf(u -> u instanceof Politist && ((Politist) u).getCodPolitist().equals(codPolitist));
    }


    public Utilizator autentificareUser(String email, String parola) {
        for (Utilizator u : utilizatori) {
            if (u.autentificare(email, parola)) {
                System.out.println("Autentificare reusita pentru: " + email);
                return u;
            }
        }
        System.out.println("Eroare: Email sau parola incorecte!");
        return null;
    }

    private void incarcaDateDeTest() {
        Administrator admin = new Administrator(1, "admin@sistem.ro", "admin123", "SuperAdmin");
        Politist politist = new Politist(2, "politist@sistem.ro", "pol123", 1001, "Sectia 1", "Agent");

        utilizatori.add(admin);
        utilizatori.add(politist);
    }
}