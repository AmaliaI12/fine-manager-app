package test.java.ro.proiect.amenzi;

import main.java.ro.proiect.amenzi.model.*;
import main.java.ro.proiect.amenzi.model.enums.TipContraventie;
import main.java.ro.proiect.amenzi.service.SistemAmenzi;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EmitereAmendaTest {

    private SistemAmenzi sistemAmenzi;
    private Politist politist;

    @BeforeEach
    public void setUp() {
        sistemAmenzi = new SistemAmenzi();
        politist = new Politist(1, "politie@test.ro", "parola", 1001, "Sectia 1", "Agent Sef");
    }

    @Test
    public void testFluxEmitereAmendaScenariiMultiple() {

        String cnpCautat = "1234567890123";
        Contravenient gasit = politist.cautaContravenient(cnpCautat, sistemAmenzi);
        assertNull(gasit, "Pas 1.1: Contravenientul nu ar trebui sa existe in baza de date inca.");

        Contravenient contravenientNou = new Contravenient(1, "sofer@test.com", "pass", cnpCautat, "Corbeanu", "Tudor", "Str. Lunga");
        assertTrue(sistemAmenzi.adaugaContravenient(contravenientNou), "Pas 1.2: Adaugarea contravenientului trebuie sa reuseasca.");

        gasit = politist.cautaContravenient(cnpCautat, sistemAmenzi);
        assertNotNull(gasit, "Pas 1.3: Dupa adaugare, politistul trebuie sa gaseasca contravenientul.");

        Vehicul vehicul = new Vehicul("B-100-ABC", "Dacia", "Logan", "SERIE12345");
        boolean vehiculAsociat = politist.inregistrareVehicul(vehicul, gasit, sistemAmenzi);
        assertTrue(vehiculAsociat, "Pas 2.1: Vehiculul trebuie sa fie asociat cu succes.");
        assertEquals(1, gasit.getListaVehicule().size(), "Pas 2.2: Lista de vehicule a cetateanului trebuie sa contina 1 element.");

        Amenda amendaBuna = new Amenda(500, "PV-12345", "2026-05-15", 1320.0, "Depasirea limitei de viteza cu 40 km/h", TipContraventie.RegimDeViteza, politist.getCodPolitist());

        boolean amendaEmisa = politist.emiteAmenda(amendaBuna, gasit, sistemAmenzi);

        assertTrue(amendaEmisa, "Pas 3.1: Amenda trebuie inregistrata cu succes in sistem.");
        assertEquals("Emisa", amendaBuna.getStatus(), "Pas 3.2: Statusul amenzii proaspat instantiata TREBUIE sa fie 'Emisa'.");
        assertEquals(1, gasit.getListaAmenzi().size(), "Pas 3.3: Amenda trebuie sa se regaseasca in istoricul contravenientului.");
        assertTrue(sistemAmenzi.getToateAmenzile().contains(amendaBuna), "Pas 3.4: Amenda trebuie inregistrata global in sistem.");
        assertEquals(1001, amendaBuna.getCodPolitist(), "Pas 3.5: Amenda trebuie sa aiba atasat codul politistului constatator.");

        boolean amendaInvalida = politist.emiteAmenda(null, gasit, sistemAmenzi);
        assertFalse(amendaInvalida, "Pas 4: Sistemul trebuie sa blocheze emiterea unei amenzi invalide (obiect null).");
    }
}