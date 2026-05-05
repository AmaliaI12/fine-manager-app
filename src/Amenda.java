import java.io.File;

public class Amenda {
    private Integer idAmenda;
    private String seriePV;
    private String dataEmiterii;
    private double sumaInitiala;
    private double sumaDePlata;
    private String status;
    private String descriereFapta;
    private TipContraventie tipContraventie;
    private Integer codPolitist;

    public double calculareReducere() {
        return 0.0;
    }

    public void actualizareStatus(String nouStatus) {
        this.status = nouStatus;
    }

    public File generarePDF() {
        return null;
    }
}