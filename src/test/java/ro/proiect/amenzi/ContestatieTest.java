package test.java.ro.proiect.amenzi;

import main.java.ro.proiect.amenzi.model.Amenda;
import main.java.ro.proiect.amenzi.model.Contestatie;
import main.java.ro.proiect.amenzi.model.enums.TipContraventie;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import static org.junit.jupiter.api.Assertions.*;

public class ContestatieTest {

    @Test
    public void testVerificareTermenLegal() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate dataCurenta = LocalDate.now();

        String dataInTermen = dataCurenta.minusDays(10).format(formatter);
        Amenda amendaInTermen = new Amenda(1, "PV-1", dataInTermen, 500, "Viteza", TipContraventie.RegimDeViteza, 101);
        Contestatie c1 = new Contestatie(101, 1, "Nu aveam viteza");
        assertTrue(c1.verificareTermenLegal(amendaInTermen), "Amenda de acum 10 zile ar trebui sa fie in termenul legal.");

        String dataLaLimita = dataCurenta.minusDays(30).format(formatter);
        Amenda amendaLimita = new Amenda(2, "PV-2", dataLaLimita, 500, "Viteza", TipContraventie.RegimDeViteza, 101);
        Contestatie c2 = new Contestatie(102, 2, "Contestatie la limita");
        assertTrue(c2.verificareTermenLegal(amendaLimita), "Amenda de acum 30 de zile ar trebui sa fie acceptata.");

        String dataDepasita = dataCurenta.minusDays(35).format(formatter);
        Amenda amendaDepasita = new Amenda(3, "PV-3", dataDepasita, 500, "Viteza", TipContraventie.RegimDeViteza, 101);
        Contestatie c3 = new Contestatie(103, 3, "Scuze de intarziere");
        assertFalse(c3.verificareTermenLegal(amendaDepasita), "Amenda de acum 35 de zile nu ar trebui sa fie acceptata.");
    }
}