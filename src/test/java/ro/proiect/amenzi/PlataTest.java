package test.java.ro.proiect.amenzi;

import main.java.ro.proiect.amenzi.model.Amenda;
import main.java.ro.proiect.amenzi.model.Plata;
import main.java.ro.proiect.amenzi.model.enums.TipContraventie;
import main.java.ro.proiect.amenzi.service.SistemAmenzi;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PlataTest {

    private SistemAmenzi sistemAmenzi;

    @BeforeEach
    public void setUp() {
        sistemAmenzi = new SistemAmenzi();
    }

    @Test
    public void testProcesarePlataScenarii() {
        Amenda a1 = new Amenda(1, "PV-1", "2026-05-01", 500, "Fapta", TipContraventie.StationareSiParcare, 101);
        Plata p1 = new Plata(1, "2026-05-08", 500, "CARD");
        assertTrue(sistemAmenzi.procesarePlata(p1, a1));
        assertEquals(0, a1.getSumaDePlata());
        assertEquals("PLATIT", a1.getStatus());

        Amenda a2 = new Amenda(2, "PV-2", "2026-05-01", 500, "Fapta", TipContraventie.StationareSiParcare, 101);
        Plata p2 = new Plata(2, "2026-05-08", 200, "TRANSFER");
        assertTrue(sistemAmenzi.procesarePlata(p2, a2));
        assertEquals(300, a2.getSumaDePlata());
        assertEquals("PLATIT_PARTIAL", a2.getStatus());

        Amenda a3 = new Amenda(3, "PV-3", "2026-05-01", 500, "Fapta", TipContraventie.StationareSiParcare, 101);
        Plata p3 = new Plata(3, "2026-05-08", 600, "CARD");
        assertTrue(sistemAmenzi.procesarePlata(p3, a3));
        assertEquals(0, a3.getSumaDePlata());
        assertEquals("PLATIT", a3.getStatus());

        Amenda a4 = new Amenda(4, "PV-4", "2026-05-01", 500, "Fapta", TipContraventie.StationareSiParcare, 101);
        Plata p4 = new Plata(4, "2026-05-08", -50, "CARD");
        assertFalse(sistemAmenzi.procesarePlata(p4, a4));
        assertEquals(500, a4.getSumaDePlata());
    }
}