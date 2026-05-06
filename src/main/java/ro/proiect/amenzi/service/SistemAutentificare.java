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
        incarcaUtilizatoriDefault();
    }

    private void incarcaUtilizatoriDefault() {
        utilizatori.add(new Administrator(1, "admin@sistem.ro", "admin123", "SuperAdmin"));
        utilizatori.add(new Politist(10, "politist@sistem.ro", "pol123", 101, "Sectia 1", "Inspector"));
    }


    public Utilizator autentificareUser(String email, String parola) {
        for (Utilizator u : utilizatori) {
            if (u.getEmail().equals(email) && u.getParola().equals(parola)) {
                return u;
            }
        }
        return null;
    }

    public List<Utilizator> getUtilizatori() {
        return utilizatori;
    }

    public boolean adaugaUtilizator(Utilizator u) {
        // Verificam daca email-ul este deja folosit
        for(Utilizator existent : utilizatori) {
            if(existent.getEmail().equalsIgnoreCase(u.getEmail())) {
                System.out.println("Eroare: Email-ul este deja inregistrat.");
                return false;
            }
        }
        return utilizatori.add(u);
    }

    public boolean stergeUtilizatorDupaCod(int codPolitist) {
        return utilizatori.removeIf(u ->
                u instanceof Politist && ((Politist) u).getCodPolitist() == codPolitist
        );
    }

    public boolean modificaPolitist(Integer codPolitist, String gradNou, String sectieNoua) {
        for (Utilizator u : utilizatori) {
            if (u instanceof Politist) {
                Politist p = (Politist) u;
                if (p.getCodPolitist().equals(codPolitist)) {
                    p.setGrad(gradNou);
                    p.setSectie(sectieNoua);
                    return true;
                }
            }
        }
        return false;
    }
}