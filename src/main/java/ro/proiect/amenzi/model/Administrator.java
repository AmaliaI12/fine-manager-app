package main.java.ro.proiect.amenzi.model;

import main.java.ro.proiect.amenzi.service.SistemAmenzi;
import main.java.ro.proiect.amenzi.service.SistemAutentificare;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

public class Administrator extends Utilizator {

    private String nivelAcces;

    public Administrator(Integer id, String email, String parola, String nivelAcces) {
        super(id, email, parola);
        this.nivelAcces = nivelAcces;
    }

    public File generareRaportIncasari(Integer luna, Integer an, List<Amenda> toateAmenzile) {
        String numeFisier = "Raport_Incasari_" + luna + "_" + an + ".txt";
        double totalIncasari = 0;

        try (FileWriter writer = new FileWriter(numeFisier)) {
            writer.write("=== RAPORT INCASARI LUNA " + luna + " ANUL " + an + " ===\n");
            writer.write("Generat de: " + this.getEmail() + " (" + this.nivelAcces + ")\n\n");

            boolean gasit = false;
            for (Amenda a : toateAmenzile) {
                if ("PLATIT".equalsIgnoreCase(a.getStatus())) {
                    gasit = true;
                    writer.write("ID Amenda: " + a.getIdAmenda() + " | Suma: " + a.getSumaDePlata() +
                            " RON | Fapta: " + a.getDescriereFapta() + "\n");
                    totalIncasari += a.getSumaDePlata();
                }
            }

            if (!gasit) {
                writer.write("Nu exista incasari (amenzi cu status PLATIT) pentru aceasta perioada.\n");
            }
            writer.write("\nTOTAL INCASARI: " + totalIncasari + " RON\n");

        } catch (IOException e) {
            System.out.println("Eroare la scrierea raportului: " + e.getMessage());
        }

        return new File(numeFisier);
    }

    public boolean actualizareRaportIncasari(File fisierRaport) {
        if (fisierRaport == null || !fisierRaport.exists()) return false;

        try (FileWriter writer = new FileWriter(fisierRaport, true)) {
            writer.write("\n[SEMNARE DIGITALA]: Raport verificat de administratorul " +
                    this.getEmail() + " la data de " + LocalDateTime.now() + "\n");
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    public boolean actualizareCuantum(SistemAmenzi sistem, String cnp, int idAmenda, double suma) {
        return sistem.actualizareSumaAmenda(cnp, idAmenda, suma);
    }

    public boolean adaugaContravenient(Contravenient c, SistemAmenzi sistem) {
        return sistem.adaugaContravenient(c);
    }

    public boolean stergeContravenient(String cnp, SistemAmenzi sistem) {
        return sistem.stergeContravenient(cnp);
    }

    public boolean modificaDateContravenient(SistemAmenzi sistem, String cnp, String nume, String prenume, String adresa) {
        return sistem.modificaContravenient(cnp, nume, prenume, adresa);
    }

    public Politist cautaPolitist(Integer cod, List<Utilizator> utilizatori) {
        for (Utilizator u : utilizatori) {
            if (u instanceof Politist && ((Politist) u).getCodPolitist().equals(cod)) {
                return (Politist) u;
            }
        }
        return null;
    }

    public boolean adaugaPolitist(Politist p, List<Utilizator> utilizatori) {
        if (cautaPolitist(p.getCodPolitist(), utilizatori) != null) return false;
        return utilizatori.add(p);
    }

    public boolean stergePolitist(Integer cod, List<Utilizator> utilizatori) {
        Politist p = cautaPolitist(cod, utilizatori);
        if (p != null) return utilizatori.remove(p);
        return false;
    }

    public boolean modificaDatePolitist(SistemAutentificare sistemAuth, Integer cod, String grad, String sectie) {
        return sistemAuth.modificaPolitist(cod, grad, sectie);
    }

    public List<Contestatie> vizualizareContestatii(SistemAmenzi sistem) {
        return sistem.getToateContestatiile();
    }

    public boolean solutioneazaContestatie(int idContestatie, String decizie, SistemAmenzi sistem) {
        Contestatie c = sistem.cautaContestatieDupaId(idContestatie);
        if (c != null) {
            // Statusul poate fi "APROBATA" (se anuleaza amenda) sau "RESPINSA" (ramane de plata)
            c.setStatus(decizie);
            System.out.println("Contestatia " + idContestatie + " a fost " + decizie);
            return true;
        }
        return false;
    }
}