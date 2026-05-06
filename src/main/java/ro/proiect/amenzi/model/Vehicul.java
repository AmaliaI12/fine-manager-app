package main.java.ro.proiect.amenzi.model;

public class Vehicul {

    private String nrInmatriculare;
    private String marca;
    private String model;
    private String serieSasiu;

    public Vehicul(String nrInmatriculare, String marca, String model, String serieSasiu) {
        this.nrInmatriculare = nrInmatriculare;
        this.marca = marca;
        this.model = model;
        this.serieSasiu = serieSasiu;
    }

    // --- Getteri si Setteri ---

    public String getNrInmatriculare() {
        return nrInmatriculare;
    }

    public void setNrInmatriculare(String nrInmatriculare) {
        this.nrInmatriculare = nrInmatriculare;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getSerieSasiu() {
        return serieSasiu;
    }

    public void setSerieSasiu(String serieSasiu) {
        this.serieSasiu = serieSasiu;
    }
}