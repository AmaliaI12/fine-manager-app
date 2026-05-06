package main.java.ro.proiect.amenzi.cli;

import main.java.ro.proiect.amenzi.model.*;
import main.java.ro.proiect.amenzi.service.SistemAmenzi;
import main.java.ro.proiect.amenzi.service.SistemAutentificare;

import java.io.File;
import java.util.List;
import java.util.Scanner;

public class ConsoleApp {

    private final SistemAutentificare sistemAutentificare;
    private final SistemAmenzi sistemAmenzi;
    private final Scanner scanner;

    public ConsoleApp() {
        this.sistemAutentificare = new SistemAutentificare();
        this.sistemAmenzi = new SistemAmenzi();
        this.scanner = new Scanner(System.in);
        main.java.ro.proiect.amenzi.DataInitializer.initializeazaDateTest(sistemAutentificare, sistemAmenzi);
    }

    public void start() {
        boolean running = true;
        System.out.println("=== BINE ATI VENIT IN SISTEMUL DE MANAGEMENT AL AMENZILOR ===");

        while (running) {
            System.out.println("\n--- Meniu Principal ---");
            System.out.println("1. Autentificare");
            System.out.println("0. Iesire din aplicatie");
            System.out.print("Alegeti o optiune: ");

            String optiune = scanner.nextLine();

            switch (optiune) {
                case "1":
                    login();
                    break;
                case "0":
                    running = false;
                    System.out.println("La revedere!");
                    break;
                default:
                    System.out.println("Optiune invalida. Va rugam sa incercati din nou.");
            }
        }
        scanner.close();
    }

    private void login() {
        System.out.print("Introduceti emailul: ");
        String email = scanner.nextLine();

        System.out.print("Introduceti parola: ");
        String parola = scanner.nextLine();

        Utilizator utilizatorLogat = sistemAutentificare.autentificareUser(email, parola);

        if (utilizatorLogat != null) {
            if (utilizatorLogat instanceof Administrator) {
                meniuAdministrator((Administrator) utilizatorLogat);
            } else if (utilizatorLogat instanceof Politist) {
                meniuPolitist((Politist) utilizatorLogat);
            } else if (utilizatorLogat instanceof Contravenient) {
                meniuContravenient((Contravenient) utilizatorLogat);
            }
        }
    }

    private void meniuAdministrator(Administrator admin) {
        boolean inMeniuAdmin = true;
        File ultimulRaportGenerat = null;

        while (inMeniuAdmin) {
            System.out.println("\n========= MENIU ADMINISTRATOR =========");
            System.out.println("1.  Generare Raport Incasari (Fisier)");
            System.out.println("2.  Actualizare/Semnare Raport existent");
            System.out.println("-----------------------------------------------");
            System.out.println("3.  Cautare Contravenient (dupa CNP)");
            System.out.println("4.  Adaugare Contravenient nou");
            System.out.println("5.  Stergere Contravenient");
            System.out.println("6.  Modificare Valoare Amenda (ID)");
            System.out.println("-----------------------------------------------");
            System.out.println("7.  Cautare Politist (dupa Cod)");
            System.out.println("8.  Adaugare Politist nou");
            System.out.println("9.  Stergere Politist");
            System.out.println("-----------------------------------------------");
            System.out.println("10. Modificare date Contravenient (Nume/Adresa)");
            System.out.println("11. Modificare date Politist (Grad/Sectie)");
            System.out.println("12. Vizualizare si Solutionare Contestatii");
            System.out.println("-----------------------------------------------");
            System.out.println("0.  Deconectare");
            System.out.print("Selectati o optiune: ");

            String optiune = scanner.nextLine();

            switch (optiune) {
                case "1":
                    try {
                        System.out.print("Luna (1-12): ");
                        int luna = Integer.parseInt(scanner.nextLine());
                        System.out.print("An: ");
                        int an = Integer.parseInt(scanner.nextLine());

                        ultimulRaportGenerat = admin.generareRaportIncasari(luna, an, sistemAmenzi.getToateAmenzile());
                        System.out.println("Raport generat: " + ultimulRaportGenerat.getName());
                    } catch (NumberFormatException e) {
                        System.out.println("Eroare: Va rugam sa introduceti cifre pentru luna si an.");
                    }
                    break;

                case "2":
                    if (ultimulRaportGenerat == null || !ultimulRaportGenerat.exists()) {
                        System.out.println("Eroare: Nu exista niciun raport generat in aceasta sesiune.");
                    } else {
                        if (admin.actualizareRaportIncasari(ultimulRaportGenerat)) {
                            System.out.println("Raportul a fost semnat digital cu succes!");
                        }
                    }
                    break;

                case "3":
                    System.out.print("Introduceti CNP contravenient: ");
                    String cnpCautat = scanner.nextLine();
                    Contravenient c = sistemAmenzi.cautaContravenient(cnpCautat);
                    if (c != null) {
                        System.out.println("Contravenient gasit: " + c.getNume() + " " + c.getPrenume());
                        System.out.println("Adresa: " + c.getAdresa());
                    } else {
                        System.out.println("Nu a fost gasit niciun contravenient cu acest CNP.");
                    }
                    break;

                case "4":
                    System.out.print("ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    System.out.print("Parola: ");
                    String parola = scanner.nextLine();
                    System.out.print("CNP: ");
                    String cnpNou = scanner.nextLine();
                    System.out.print("Nume: ");
                    String nume = scanner.nextLine();
                    System.out.print("Prenume: ");
                    String prenume = scanner.nextLine();
                    System.out.print("Adresa: ");
                    String adresa = scanner.nextLine();

                    Contravenient nouContravenient = new Contravenient(id, email, parola, cnpNou, nume, prenume, adresa);
                    if (admin.adaugaContravenient(nouContravenient, sistemAmenzi)) {
                        System.out.println("Contravenientul a fost adaugat in baza de date.");
                    }
                    break;

                case "5":
                    System.out.print("Introduceti CNP pentru stergere: ");
                    String cnpDeSters = scanner.nextLine();
                    if (admin.stergeContravenient(cnpDeSters, sistemAmenzi)) {
                        System.out.println("Contravenientul a fost eliminat cu succes.");
                    } else {
                        System.out.println("Eroare: CNP-ul nu a fost gasit.");
                    }
                    break;

                case "6":
                    System.out.print("Introduceti CNP Contravenient: ");
                    String cnpAmenda = scanner.nextLine();
                    Contravenient cont = sistemAmenzi.cautaContravenient(cnpAmenda);

                    if (cont != null) {
                        if (cont.getListaAmenzi().isEmpty()) {
                            System.out.println("Acest contravenient nu are amenzi.");
                        } else {
                            System.out.println("Amenzi gasite:");
                            for (Amenda a : cont.getListaAmenzi()) {
                                System.out.println("ID: " + a.getIdAmenda() + " | Suma curenta: " + a.getSumaDePlata());
                            }

                            try {
                                System.out.print("Introduceti ID-ul amenzii: ");
                                int idA = Integer.parseInt(scanner.nextLine());
                                System.out.print("Noua suma de plata: ");
                                double sA = Double.parseDouble(scanner.nextLine());

                                if (admin.actualizareCuantum(sistemAmenzi, cnpAmenda, idA, sA)) {
                                    System.out.println("Suma a fost modificata cu succes!");
                                } else {
                                    System.out.println("Eroare: ID amenda incorect.");
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Eroare: Introduceti valori numerice.");
                            }
                        }
                    } else {
                        System.out.println("Contravenient negasit.");
                    }
                    break;

                case "7":
                    System.out.print("Introduceti Cod Politist: ");
                    try {
                        int codP = Integer.parseInt(scanner.nextLine());
                        Politist pol = admin.cautaPolitist(codP, sistemAutentificare.getUtilizatori());
                        if (pol != null) {
                            System.out.println("Politist gasit: " + pol.getEmail() + " | Grad: " + pol.getGrad());
                        } else {
                            System.out.println("Nu exista politist cu acest cod.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Codul trebuie sa fie un numar.");
                    }
                    break;

                case "8":
                    try {
                        System.out.print("Email: ");
                        String emailP = scanner.nextLine();
                        System.out.print("Parola: ");
                        String passP = scanner.nextLine();
                        System.out.print("Cod Politist: ");
                        int cp = Integer.parseInt(scanner.nextLine());
                        System.out.print("Sectie: ");
                        String sectie = scanner.nextLine();
                        System.out.print("Grad: ");
                        String grad = scanner.nextLine();

                        Politist pNou = new Politist(cp, emailP, passP, cp, sectie, grad);
                        if (admin.adaugaPolitist(pNou, sistemAutentificare.getUtilizatori())) {
                            System.out.println("Politistul a fost inregistrat.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Eroare la introducerea datelor numerice.");
                    }
                    break;

                case "9":
                    System.out.print("Cod Politist pentru stergere: ");
                    try {
                        int codSters = Integer.parseInt(scanner.nextLine());
                        if (admin.stergePolitist(codSters, sistemAutentificare.getUtilizatori())) {
                            System.out.println("Politist eliminat din sistem.");
                        } else {
                            System.out.println("Codul nu a fost gasit.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Codul trebuie sa fie un numar.");
                    }
                    break;

                case "10":
                    System.out.print("CNP Contravenient de modificat: ");
                    String cnpM = scanner.nextLine();
                    if (sistemAmenzi.cautaContravenient(cnpM) != null) {
                        System.out.print("Nume nou: "); String numeN = scanner.nextLine();
                        System.out.print("Prenume nou: "); String prenumeN = scanner.nextLine();
                        System.out.print("Adresa noua: "); String adresaN = scanner.nextLine();

                        if (admin.modificaDateContravenient(sistemAmenzi, cnpM, numeN, prenumeN, adresaN)) {
                            System.out.println("Datele contravenientului au fost actualizate!");
                        }
                    } else System.out.println("Contravenientul nu a fost gasit.");
                    break;

                case "11":
                    System.out.print("Cod Politist de modificat: ");
                    try {
                        int codM = Integer.parseInt(scanner.nextLine());
                        if (admin.cautaPolitist(codM, sistemAutentificare.getUtilizatori()) != null) {
                            System.out.print("Grad nou: "); String gradN = scanner.nextLine();
                            System.out.print("Sectie noua: "); String sectieN = scanner.nextLine();

                            if (admin.modificaDatePolitist(sistemAutentificare, codM, gradN, sectieN)) {
                                System.out.println("Datele politistului au fost actualizate!");
                            }
                        } else System.out.println("Politistul nu a fost gasit.");
                    } catch (NumberFormatException e) {
                        System.out.println("Codul trebuie sa fie un numar.");
                    }
                    break;

                case "12":
                    List<Contestatie> listaC = admin.vizualizareContestatii(sistemAmenzi);
                    if (listaC.isEmpty()) {
                        System.out.println("Nu exista contestatii depuse.");
                    } else {
                        System.out.println("\n--- LISTA CONTESTATII IN ASTEPTARE ---");
                        for (Contestatie contest : listaC) {
                            System.out.println("ID: " + contest.getIdContestatie() + " | Status: " + contest.getStatus());
                        }

                        System.out.print("\nIntroduceti ID Contestatie pentru solutionare (sau 0 pentru inapoi): ");
                        int idC = Integer.parseInt(scanner.nextLine());
                        if (idC != 0) {
                            System.out.print("Decizie (APROBATA/RESPINSA): ");
                            String decizie = scanner.nextLine().toUpperCase();
                            admin.solutioneazaContestatie(idC, decizie, sistemAmenzi);
                        }
                    }
                    break;

                case "0":
                    admin.deconectare();
                    inMeniuAdmin = false;
                    break;

                default:
                    System.out.println("Optiune invalida. Va rugam alegeti intre 0 si 9.");
            }
        }
    }

    private void meniuPolitist(Politist politist) {
        boolean inMeniuPol = true;

        while (inMeniuPol) {
            System.out.println("\n========= MENIU POLITIST =========");
            System.out.println("Polițist: " + politist.getGrad() + " | Cod: " + politist.getCodPolitist());
            System.out.println("-------------------------------------------");
            System.out.println("1. Căutare Contravenient și Vehicule");
            System.out.println("2. Vizualizare Istoric Amenzi (după CNP)");
            System.out.println("3. Emitere Amendă Nouă");
            System.out.println("4. Înregistrare Vehicul pe Contravenient");
            System.out.println("0. Deconectare");
            System.out.print("Opțiune: ");

            String optiune = scanner.nextLine();

            switch (optiune) {
                case "1":
                    System.out.print("Introduceți CNP: ");
                    Contravenient c = politist.cautaContravenient(scanner.nextLine(), sistemAmenzi);
                    if (c != null) {
                        System.out.println("Nume: " + c.getNume() + " " + c.getPrenume());
                        System.out.println("Vehicule deținute:");
                        for (Vehicul v : c.getListaVehicule()) {
                            System.out.println(" - " + v.getMarca() + " [" + v.getNrInmatriculare() + "]");
                        }
                    } else System.out.println("Contravenient negăsit.");
                    break;

                case "2":
                    System.out.print("Introduceți CNP: ");
                    List<Amenda> istoric = politist.vizualizareIstoric(scanner.nextLine(), sistemAmenzi);
                    if (istoric != null) {
                        if (istoric.isEmpty()) System.out.println("Nu are amenzi în istoric.");
                        else {
                            for (Amenda a : istoric) {
                                System.out.println("ID: " + a.getIdAmenda() + " | Sumă: " + a.getSumaDePlata() + " | Status: " + a.getStatus());
                            }
                        }
                    } else System.out.println("Contravenient negăsit.");
                    break;

                case "3":
                    System.out.print("CNP Contravenient: ");
                    Contravenient cont = politist.cautaContravenient(scanner.nextLine(), sistemAmenzi);
                    if (cont != null) {
                        try {
                            System.out.print("ID Amendă (unic): ");
                            int id = Integer.parseInt(scanner.nextLine());
                            System.out.print("Serie PV: ");
                            String serie = scanner.nextLine();
                            System.out.print("Suma inițială: ");
                            double suma = Double.parseDouble(scanner.nextLine());
                            System.out.print("Descriere faptă: ");
                            String desc = scanner.nextLine();

                            System.out.println("Tip: 1.Viteză, 2.Documente, 3.Comportament, 4.Parcare");
                            int tipIdx = Integer.parseInt(scanner.nextLine());
                            main.java.ro.proiect.amenzi.model.enums.TipContraventie tip =
                                    main.java.ro.proiect.amenzi.model.enums.TipContraventie.values()[tipIdx - 1];

                            Amenda noua = new Amenda(id, serie, "2026-05-21", suma, desc, tip, politist.getCodPolitist());
                            if (politist.emiteAmenda(noua, cont, sistemAmenzi)) {
                                System.out.println("Amenda emisa cu succes!");
                            }
                        } catch (Exception e) {
                            System.out.println("Eroare la introducere: " + e.getMessage());
                        }
                    } else System.out.println("Contravenientul nu exista în sistem!");
                    break;

                case "4":
                    System.out.print("CNP Proprietar: ");
                    Contravenient prop = politist.cautaContravenient(scanner.nextLine(), sistemAmenzi);
                    if (prop != null) {
                        System.out.print("Nr. inmatriculare: ");
                        String nr = scanner.nextLine();
                        System.out.print("Marca: ");
                        String marca = scanner.nextLine();
                        System.out.print("Model: ");
                        String mod = scanner.nextLine();
                        System.out.print("Serie sasiu: ");
                        String sasiu = scanner.nextLine();

                        Vehicul vNou = new Vehicul(nr, marca, mod, sasiu);
                        if (politist.inregistrareVehicul(vNou, prop, sistemAmenzi)) {
                            System.out.println("Vehicul inregistrat cu succes pe numele contravenientului.");
                        }
                    } else System.out.println("Contravenient negasit.");
                    break;

                case "0":
                    politist.deconectare();
                    inMeniuPol = false;
                    break;

                default:
                    System.out.println("Opțiune invalidă.");
            }
        }
    }

    private void meniuContravenient(Contravenient c) {
        boolean inMeniuCon = true;
        while (inMeniuCon) {
            System.out.println("\n========= MENIU CETATEAN (" + c.getNume() + " " + c.getPrenume() + ") =========");
            System.out.println("1. Vizualizare Amenzi Proprii");
            System.out.println("2. Plateste o Amenda");
            System.out.println("3. Depune Contestatie");
            System.out.println("0. Deconectare");
            System.out.print("Optiune: ");

            String opt = scanner.nextLine();
            switch (opt) {
                case "1":
                    List<Amenda> amenzi = c.vizualizareAmenzi();
                    if (amenzi.isEmpty()) System.out.println("Nu aveti amenzi inregistrate.");
                    else {
                        for (Amenda a : amenzi) {
                            System.out.println("ID: " + a.getIdAmenda() + " | Suma: " + a.getSumaDePlata() + " | Status: " + a.getStatus());
                        }
                    }
                    break;

                case "2":
                    System.out.print("Introduceti ID-ul amenzii de platit: ");
                    try {
                        int id = Integer.parseInt(scanner.nextLine());
                        System.out.print("Metoda plata (CARD/TRANSFER): ");
                        String metoda = scanner.nextLine();
                        if (c.platesteAmenda(id, metoda, sistemAmenzi)) {
                            System.out.println("Plata a fost efectuata cu succes!");
                        } else {
                            System.out.println("Eroare: Amenda nu a fost gasita sau suma este incorecta.");
                        }
                    } catch (Exception e) {
                        System.out.println("Eroare la procesarea platii.");
                    }
                    break;

                case "3":
                    System.out.print("Introduceti ID-ul amenzii pentru contestare: ");
                    try {
                        int idContest = Integer.parseInt(scanner.nextLine());
                        System.out.print("Motivul contestatiei: ");
                        String motiv = scanner.nextLine();
                        c.depunereContestatie(idContest, motiv, sistemAmenzi);
                        System.out.println("Contestatia a fost trimisa spre analiza.");
                    } catch (Exception e) {
                        System.out.println("Eroare la depunerea contestatiei.");
                    }
                    break;

                case "0":
                    c.deconectare();
                    inMeniuCon = false;
                    break;

                default:
                    System.out.println("Optiune invalida.");
            }
        }
    }
}