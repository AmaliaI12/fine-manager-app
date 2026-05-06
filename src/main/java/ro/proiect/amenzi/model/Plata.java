package main.java.ro.proiect.amenzi.model;

public class Plata {

    private Integer idTranzactie;
    private String dataPlatii;
    private double sumaAchitata;
    private String metodaPlata;

    public Plata(Integer idTranzactie, String dataPlatii, double sumaAchitata, String metodaPlata) {
        this.idTranzactie = idTranzactie;
        this.dataPlatii = dataPlatii;
        this.sumaAchitata = sumaAchitata;
        this.metodaPlata = metodaPlata;
    }

    public Integer getIdTranzactie() {
        return idTranzactie;
    }

    public void setIdTranzactie(Integer idTranzactie) {
        this.idTranzactie = idTranzactie;
    }

    public String getDataPlatii() {
        return dataPlatii;
    }

    public void setDataPlatii(String dataPlatii) {
        this.dataPlatii = dataPlatii;
    }

    public double getSumaAchitata() {
        return sumaAchitata;
    }

    public void setSumaAchitata(double sumaAchitata) {
        this.sumaAchitata = sumaAchitata;
    }

    public String getMetodaPlata() {
        return metodaPlata;
    }

    public void setMetodaPlata(String metodaPlata) {
        this.metodaPlata = metodaPlata;
    }
}