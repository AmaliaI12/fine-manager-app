import java.io.File;

public class Administrator extends Utilizator {
    private String nivelAcces;

    public File generareRaportIncasari(Integer luna, Integer an) {
        return null;
    }

    public void actualizareRaportIncasari(Integer idRaport) {
    }

    public void actualizareCuantum(double valoareNoua) {
    }

    public boolean adaugareContraventient(Contravenient c) {
        return false;
    }

    public boolean modificareContraventient(String cnp, Contravenient dateNoi) {
        return false;
    }

    public boolean stergereContraventient(String cnp) {
        return false;
    }

    public boolean adaugarePolitist(Politist p) {
        return false;
    }

    public boolean modificarePolitist(Integer codPolitist, Politist dateNoi) {
        return false;
    }

    public boolean stergerePolitist(Integer codPolitist) {
        return false;
    }
}