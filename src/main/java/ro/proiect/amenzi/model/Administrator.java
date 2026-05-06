package main.java.ro.proiect.amenzi.model;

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

    public String getNivelAcces() {
        return nivelAcces;
    }

    public void setNivelAcces(String nivelAcces) {
        this.nivelAcces = nivelAcces;
    }

    public File generareRaportIncasari(Integer luna, Integer an, List<Amenda> toateAmenzile) {
        String numeFisier = "Raport_Incasari_" + luna + "_" + an + ".txt";
        double totalIncasari = 0;

        try (FileWriter writer = new FileWriter(numeFisier)) {
            writer.write("=== RAPORT INCASARI LUNA " + luna + " ANUL " + an + " ===\n");
            writer.write("Generat de: " + this.getEmail() + "\n\n");

            boolean gasit = false;
            for (Amenda a : toateAmenzile) {
                if ("PLATIT".equalsIgnoreCase(a.getStatus())) {
                    gasit = true;
                    String detalii = "ID Amenda: " + a.getIdAmenda() + " | Suma: " + a.getSumaDePlata() + " RON | Fapta: " + a.getDescriereFapta();
                    writer.write(detalii + "\n");
                    totalIncasari += a.getSumaDePlata();
                }
            }

            if (!gasit) {
                writer.write("Nu exista incasari pentru aceasta perioada.\n");
            }
            writer.write("\nTOTAL INCASARI: " + totalIncasari + " RON\n");

        } catch (IOException e) {
            System.out.println("Eroare in logica de scriere: " + e.getMessage());
        }

        return new File(numeFisier);
    }

    public boolean actualizareRaportIncasari(File fisierRaport) {
        if (fisierRaport == null || !fisierRaport.exists()) {
            return false;
        }
        try (FileWriter writer = new FileWriter(fisierRaport, true)) {
            writer.write("\n[Actualizare]: Raport revizuit si aprobat de " + this.getEmail() + " la " + LocalDateTime.now() + "\n");
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    public boolean actualizareCuantum(Contravenient c, int idAmenda, double valoareNoua) {
        if (c == null) return false;

        for (Amenda a : c.getListaAmenzi()) {
            if (a.getIdAmenda() == idAmenda) {
                a.setSumaDePlata(valoareNoua);
                return true;
            }
        }
        return false;
    }

    public boolean adaugareContravenient(Contravenient c) {
        return true;
    }

    public boolean modificareContravenient(String cnp, Contravenient dateNoi) {
        return true;
    }

    public boolean stergereContravenient(String cnp) {
        return true;
    }

    public boolean adaugarePolitist(Politist p) {
        return true;
    }

    public boolean modificarePolitist(Integer codPolitist, Politist dateNoi) {
        return true;
    }

    public boolean stergerePolitist(Integer codPolitist) {
        return true;
    }
}