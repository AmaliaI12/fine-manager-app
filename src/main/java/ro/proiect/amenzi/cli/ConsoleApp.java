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
            }
        }
    }

    private void meniuAdministrator(Administrator admin) {
        boolean inMeniuAdmin = true;
        File ultimulRaportGenerat = null;

        while (inMeniuAdmin) {
            System.out.println("\n========= PANOU CONTROL ADMINISTRATOR =========");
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
                    System.out.print("CNP: "); String cnpNou = scanner.nextLine();
                    System.out.print("Nume: "); String nume = scanner.nextLine();
                    System.out.print("Prenume: "); String prenume = scanner.nextLine();
                    System.out.print("Adresa: "); String adresa = scanner.nextLine();

                    Contravenient nouContravenient = new Contravenient(cnpNou, nume, prenume, adresa);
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
                        System.out.print("Email: "); String emailP = scanner.nextLine();
                        System.out.print("Parola: "); String passP = scanner.nextLine();
                        System.out.print("Cod Politist: "); int cp = Integer.parseInt(scanner.nextLine());
                        System.out.print("Sectie: "); String sectie = scanner.nextLine();
                        System.out.print("Grad: "); String grad = scanner.nextLine();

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
        boolean inMeniuPolitist = true;
        while (inMeniuPolitist) {
            System.out.println("\n--- Meniu Politist (" + politist.getGrad() + " - " + politist.getSectie() + ") ---");
            System.out.println("1. Cautare contravenient dupa CNP");
            System.out.println("2. Vizualizare istoric amenzi contravenient");
            System.out.println("0. Deconectare");
            System.out.print("Alegeti o optiune: ");

            String optiune = scanner.nextLine();

            switch (optiune) {
                case "1":
                    System.out.print("Introduceti CNP-ul: ");
                    String cnpCautat = scanner.nextLine();
                    // Apelam sistemul pentru a gasi datele
                    if (sistemAmenzi.cautaContravenient(cnpCautat) != null) {
                        System.out.println("Contravenient gasit in baza de date.");
                    }
                    break;
                case "2":
                    System.out.println("Functionalitate in curs de implementare...");
                    break;
                case "0":
                    politist.deconectare();
                    inMeniuPolitist = false;
                    break;
                default:
                    System.out.println("Optiune invalida.");
            }
        }
    }
}