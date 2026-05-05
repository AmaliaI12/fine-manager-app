import java.io.File;
import java.util.Date;
import java.util.List;

public class Contestatie {
    private int idContestatie;
    private String motiv;
    private Date dataDepunere;
    private String status;
    private List<File> fisiereAtasate;
    private int limitaZileLegale = 30; // Valoare default conform diagramei

    public boolean verificareTermenLegal(Amenda amenda) {
        return false;
    }

    public boolean validareFisiere() {
        return false;
    }

    public void salvareDateSiDovezi() {
    }

    public String generareNumarInregistrare() {
        return "";
    }

    public void getDetalii() {
        // Return type nu este specificat in diagrama, presupunem afisare (void)
        // sau se poate modifica sa returneze un String/Object.
    }

    public void setStatus(String noulStatus) {
        this.status = noulStatus;
    }
}