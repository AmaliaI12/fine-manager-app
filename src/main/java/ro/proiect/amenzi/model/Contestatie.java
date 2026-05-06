package main.java.ro.proiect.amenzi.model;

import java.io.File;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Contestatie {

    private int idContestatie;
    private int idAmenda;
    private String motiv;
    private Date dataDepunere;
    private String status;     // Ex: "In asteptare", "Aprobata", "Respinsa"
    private List<File> fisiereAtasate;

    private final int limitaZileLegale = 30;

    public Contestatie(int idContestatie, int idAmenda, String motiv) {
        this.idContestatie = idContestatie;
        this.idAmenda = idAmenda;
        this.motiv = motiv;
        this.dataDepunere = new Date();
        this.status = "In asteptare";
        this.fisiereAtasate = new ArrayList<>();
    }

    public boolean verificareTermenLegal(Amenda amenda) {
        try {
            LocalDate dataContestatie = this.dataDepunere.toInstant()
                    .atZone(ZoneId.systemDefault())
                    .toLocalDate();

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate dataAmenda = LocalDate.parse(amenda.getDataEmiterii(), formatter);

            long zileDiferenta = ChronoUnit.DAYS.between(dataAmenda, dataContestatie);

            if (zileDiferenta <= limitaZileLegale) {
                System.out.println("Termen legal respectat: " + zileDiferenta + " zile trecute de la amenda.");
                return true;
            } else {
                System.out.println("Termen legal depasit! Au trecut " + zileDiferenta + " zile.");
                return false;
            }
        } catch (Exception e) {
            System.out.println("Eroare la procesarea datelor pentru verificare: " + e.getMessage());
            return false;
        }
    }


    public boolean validareFisiere() {
        if (fisiereAtasate == null || fisiereAtasate.isEmpty()) {
            System.out.println("Validare esuata: Trebuie sa atasati cel putin o dovada (fisier/imagine).");
            return false;
        }
        System.out.println("Validare reusita: Exista " + fisiereAtasate.size() + " dovezi atasate.");
        return true;
    }


    public void salvareDateSiDovezi() {
        if (validareFisiere()) {
            System.out.println("Salvare in curs pentru contestatia #" + idContestatie + "...");
            for (File f : fisiereAtasate) {
                System.out.println("Fisierul '" + f.getName() + "' a fost arhivat in dosarul digital.");
            }
            System.out.println("Succes: Toate datele au fost securizate.");
        } else {
            System.out.println("Eroare: Nu se pot salva datele fara dovezi valide.");
        }
    }

    public String generareNumarInregistrare() {
        // Format: REG-AN-LUNA-ID (Ex: REG-2024-05-123)
        LocalDate acum = LocalDate.now();
        return "REG-" + acum.getYear() + "-" + acum.getMonthValue() + "-" + idContestatie;
    }

    public void getDetalii() {
        System.out.println("\n-------------------------------------------");
        System.out.println("DETALII CONTESTATIE #" + idContestatie);
        System.out.println("Numar Inregistrare: " + generareNumarInregistrare());
        System.out.println("Vizeaza Amenda ID: " + idAmenda);
        System.out.println("Data Depunere: " + dataDepunere);
        System.out.println("Status: " + status);
        System.out.println("Motiv: " + motiv);
        System.out.println("Numar fisiere dovezi: " + fisiereAtasate.size());
        System.out.println("-------------------------------------------\n");
    }


    public int getIdContestatie() { return idContestatie; }
    public void setIdContestatie(int idContestatie) { this.idContestatie = idContestatie; }

    public int getIdAmenda() { return idAmenda; }
    public void setIdAmenda(int idAmenda) { this.idAmenda = idAmenda; }

    public String getMotiv() { return motiv; }
    public void setMotiv(String motiv) { this.motiv = motiv; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public List<File> getFisiereAtasate() { return fisiereAtasate; }
    public void setFisiereAtasate(List<File> fisiereAtasate) { this.fisiereAtasate = fisiereAtasate; }


    public void adaugaFisier(File f) {
        if (f != null) {
            this.fisiereAtasate.add(f);
            System.out.println("Dovada adaugata: " + f.getName());
        }
    }
}