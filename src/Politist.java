import java.util.List;

public class Politist extends Utilizator {
    private Integer codPolitist;
    private String sectie;
    private String grad;

    public Contravenient cautaContravenient(String cnp) {
        return null;
    }

    public boolean emitereAmenda(Amenda a) {
        return false;
    }

    public List<Amenda> vizualizareIstoric(String cnp) {
        return null;
    }

    public boolean inregistrareVehicul(Vehicul v) {
        return false;
    }
}