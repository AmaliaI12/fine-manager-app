package main.java.ro.proiect.amenzi.model;

import main.java.ro.proiect.amenzi.model.enums.TipContraventie;
import java.io.File;

public class Amenda {

    private Integer idAmenda;
    private String seriePV; // PV = Proces Verbal
    private String dataEmiterii;
    private double sumaInitiala;
    private double sumaDePlata;
    private String status; // Ex: "Neplatita", "Platita Partial", "Platita", "Contestata"
    private String descriereFapta;
    private TipContraventie tipContraventie;
    private Integer codPolitist;

    // Constructor complet
    public Amenda(Integer idAmenda, String seriePV, String dataEmiterii, double sumaInitiala,
                  String descriereFapta, TipContraventie tipContraventie, Integer codPolitist) {
        this.idAmenda = idAmenda;
        this.seriePV = seriePV;
        this.dataEmiterii = dataEmiterii;
        this.sumaInitiala = sumaInitiala;
        this.descriereFapta = descriereFapta;
        this.tipContraventie = tipContraventie;
        this.codPolitist = codPolitist;

        // Logica de business implicita:
        this.sumaDePlata = sumaInitiala; // Initial, suma de plata este suma intreaga
        this.status = "Emisa";           // Statusul initial
    }

    // --- Getteri si Setteri ---

    public Integer getIdAmenda() {
        return idAmenda;
    }

    public void setIdAmenda(Integer idAmenda) {
        this.idAmenda = idAmenda;
    }

    public String getSeriePV() {
        return seriePV;
    }

    public void setSeriePV(String seriePV) {
        this.seriePV = seriePV;
    }

    public String getDataEmiterii() {
        return dataEmiterii;
    }

    public void setDataEmiterii(String dataEmiterii) {
        this.dataEmiterii = dataEmiterii;
    }

    public double getSumaInitiala() {
        return sumaInitiala;
    }

    public void setSumaInitiala(double sumaInitiala) {
        this.sumaInitiala = sumaInitiala;
    }

    public double getSumaDePlata() {
        return sumaDePlata;
    }

    public void setSumaDePlata(double sumaDePlata) {
        this.sumaDePlata = sumaDePlata;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDescriereFapta() {
        return descriereFapta;
    }

    public void setDescriereFapta(String descriereFapta) {
        this.descriereFapta = descriereFapta;
    }

    public TipContraventie getTipContraventie() {
        return tipContraventie;
    }

    public void setTipContraventie(TipContraventie tipContraventie) {
        this.tipContraventie = tipContraventie;
    }

    public Integer getCodPolitist() {
        return codPolitist;
    }

    public void setCodPolitist(Integer codPolitist) {
        this.codPolitist = codPolitist;
    }

    // --- Semnaturile metodelor din diagrama ---

    /**
     * Calculeaza si returneaza reducerea (de obicei jumatate din minimul prevazut de lege,
     * daca se plateste in 15 zile). Aici implementam o logica simpla pentru exemplu.
     */
    public double calculareReducere() {
        // Reducere de 50% aplicata pe suma de plata (ca exemplu)
        double reducere = this.sumaInitiala / 2;
        System.out.println("S-a calculat o reducere de: " + reducere + " RON.");
        return reducere;
    }

    /**
     * Actualizeaza statusul curent al amenzii.
     */
    public void actualizareStatus(String nouStatus) {
        this.status = nouStatus;
        System.out.println("Statusul amenzii " + this.idAmenda + " a fost actualizat la: " + nouStatus);
    }

    /**
     * Genereaza un fisier PDF cu detaliile amenzii.
     * in modul CLI, vom simula crearea fisierului.
     */
    public File generarePDF() {
        String numeFisier = "Amenda_" + this.seriePV + "_" + this.idAmenda + ".pdf";
        System.out.println("Se genereaza PDF-ul pentru amenda: " + numeFisier);

        // Returnam un obiect File "mock" (simulat)
        return new File(numeFisier);
    }
}