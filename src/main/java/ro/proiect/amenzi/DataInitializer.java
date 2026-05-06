package main.java.ro.proiect.amenzi.repository;

import main.java.ro.proiect.amenzi.model.*;
import main.java.ro.proiect.amenzi.model.enums.TipContraventie;
import main.java.ro.proiect.amenzi.service.SistemAmenzi;
import main.java.ro.proiect.amenzi.service.SistemAutentificare;

public class DataInitializer {

    public static void initializeazaDateTest(SistemAutentificare auth, SistemAmenzi sistem) {

        // 1. GENERARE ADMINISTRATOR
        Administrator admin = new Administrator(1, "admin@sistem.ro", "admin123", "Seful Politiei Rutiere");
        auth.adaugaUtilizator(admin);

        // 2. GENERARE 3 POLITISTI
        Politist p1 = new Politist(10, "popescu.ion@politia.ro", "pol1", 101, "Sectia 1 - Bucuresti", "Inspector");
        Politist p2 = new Politist(11, "ionescu.dan@politia.ro", "pol2", 102, "Sectia Autostrazi", "Agent Sef");
        Politist p3 = new Politist(12, "vasile.marin@politia.ro", "pol3", 103, "Sectia 4 - Cluj", "Subcomisar");

        auth.adaugaUtilizator(p1);
        auth.adaugaUtilizator(p2);
        auth.adaugaUtilizator(p3);

        // 3. GENERARE 7 CONTRAVENIENTI
        String[] nume = {"Ionescu", "Popa", "Radu", "Stoica", "Dumitru", "Stan", "Gheorghe"};
        String[] prenume = {"Andrei", "Elena", "Marius", "Cristina", "Vlad", "Anca", "Stefan"};
        String[] orase = {"Bucuresti", "Iasi", "Timisoara", "Constanta", "Brasov", "Sibiu", "Craiova"};

        for (int i = 0; i < 7; i++) {
            int idContravenient = 100 + i;
            String email = prenume[i].toLowerCase() + "." + nume[i].toLowerCase() + "@gmail.com";
            String cnp = "1900101" + (100000 + i * 73);

            Contravenient c = new Contravenient(
                    idContravenient, email, "parola" + i, cnp, nume[i], prenume[i], "Str. Libertatii nr. " + (i + 10) + ", " + orase[i]
            );

            // 4. GENERARE 2-3 AMENZI PENTRU FIECARE CONTRAVENIENT
            int numarAmenzi = (i % 2 == 0) ? 2 : 3;
            for (int j = 0; j < numarAmenzi; j++) {
                int idAmenda = (i + 1) * 10 + j;
                double suma = 200 + (j * 150) + (i * 50);

                // Variem tipurile de contraventie
                TipContraventie tip = TipContraventie.values()[(i + j) % 4];

                // Variem politistul care a dat amenda
                int codPol = 101 + (j % 3);

                Amenda amenda = new Amenda(
                        idAmenda,
                        "PV-" + idAmenda,
                        "2024-05-" + (10 + j),
                        suma,
                        "S-a constatat incalcarea normelor privind " + tip.toString(),
                        tip,
                        codPol
                );

                // Inregistram amenda in sistem si o adaugam contravenientului
                sistem.inregistreazaAmendaGlobal(amenda);
                c.getListaAmenzi().add(amenda);

                // Simulam ca unele amenzi sunt deja platite pentru raportul adminului
                if ((i + j) % 3 == 0) {
                    amenda.setStatus("PLATIT");
                    amenda.setSumaDePlata(0);
                }
            }

            // Inregistram contravenientul atat ca utilizator cat si in sistemul de amenzi
            auth.adaugaUtilizator(c);
            sistem.adaugaContravenient(c);
        }

        System.out.println(">>> Sistemul a fost populat cu succes pentru testare! <<<");
        System.out.println("- 1 Administrator");
        System.out.println("- 3 Politisti");
        System.out.println("- 7 Contravenienti cu istoric de amenzi.");
    }
}