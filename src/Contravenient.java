import java.util.ArrayList;
import java.util.List;

public class Contravenient extends Utilizator {
    private String CNP;
    private String nume;
    private String prenume;
    private String adresa;
    private ArrayList<Vehicul> listaVehicule;
    private ArrayList<Amenda> listaAmenzi;

    public List<Amenda> vizualizareAmenzi() {
        return this.listaAmenzi;
    }

    public boolean platesteAmenda(Integer idAmenda) {
        return false;
    }

    public boolean depunereContestatie(Integer idAmenda, String motiv) {
        return false;
    }
}