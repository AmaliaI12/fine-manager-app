package main.java.ro.proiect.amenzi.model;

import main.java.ro.proiect.amenzi.service.SistemAmenzi;
import java.util.ArrayList;
import java.util.List;

public class Contravenient extends Utilizator {

    private String cnp;
    private String nume;
    private String prenume;
    private String adresa;

    private List<Vehicul> listaVehicule;
    private List<Amenda> listaAmenzi;

    public Contravenient(Integer id, String email, String parola, String cnp, String nume, String prenume, String adresa) {
        super(id, email, parola);
        this.cnp = cnp;
        this.nume = nume;
        this.prenume = prenume;
        this.adresa = adresa;
        this.listaVehicule = new ArrayList<>();
        this.listaAmenzi = new ArrayList<>();
    }

    public String getCnp() {
        return cnp;
    }

    public void setCnp(String cnp) {
        this.cnp = cnp;
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public String getPrenume() {
        return prenume;
    }

    public void setPrenume(String prenume) {
        this.prenume = prenume;
    }

    public String getAdresa() {
        return adresa;
    }

    public void setAdresa(String adresa) {
        this.adresa = adresa;
    }

    public List<Vehicul> getListaVehicule() {
        return listaVehicule;
    }

    public void setListaVehicule(List<Vehicul> listaVehicule) {
        this.listaVehicule = listaVehicule;
    }

    public List<Amenda> getListaAmenzi() {
        return listaAmenzi;
    }

    public void setListaAmenzi(List<Amenda> listaAmenzi) {
        this.listaAmenzi = listaAmenzi;
    }



    public List<Amenda> vizualizareAmenzi() {
        return this.listaAmenzi;
    }

    public boolean platesteAmenda(int idAmenda, String metoda, SistemAmenzi sistem) {
        for (Amenda a : listaAmenzi) {
            if (a.getIdAmenda() == idAmenda) {
                Plata p = new Plata((int)(Math.random()*1000), "2024-05-22", a.getSumaDePlata(), metoda);
                return sistem.procesarePlata(p, a);
            }
        }
        return false;
    }


    public void depunereContestatie(int idAmenda, String motiv, SistemAmenzi sistem) {
        for (Amenda a : getListaAmenzi()) {
            if (a.getIdAmenda() == idAmenda) {
                a.setStatus("CONTESTATA");

                int idContestatie = (int)(Math.random() * 1000);
                Contestatie noua = new Contestatie(idContestatie,idAmenda, motiv);

                sistem.inregistreazaContestatie(noua);

                System.out.println("Contestatia a fost depusa cu succes. ID Inregistrare: " + noua.generareNumarInregistrare());
                return;
            }
        }
        System.out.println("Amenda cu ID-ul specificat nu a fost gasita.");
    }
}