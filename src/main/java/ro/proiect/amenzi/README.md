# Sistem de Management al Amenzilor (CLI)

---

O aplicatie Java de tip Command Line Interface (CLI) destinata gestionarii proceselor verbale, contravenientilor si amenzilor, utilizand o arhitectura stratificata si principii OOP.

## Structura Proiectului

---
Proiectul este organizat in pachete pentru o separare clara a responsabilitatilor:
- **model**: Contine entitatile de baza (Utilizator, Administrator, Politist, Contravenient, Amenda, Vehicul, Contestatie, Plata).
- **service**: Gestionarea logicii de business si a datelor (SistemAmenzi, SistemAutentificare).
- **cli**: Interfata cu utilizatorul si gestionarea meniurilor.
- **util**: Initializarea datelor de test (DataInitializer).

## Functionalitati Principale

---

### 1. Rol: Administrator
- **Rapoarte Financiare**: Generare rapoarte de incasari in format .txt pentru o anumita luna si an.
- **Management Utilizatori**: Adaugare, cautare, modificare si stergere pentru Politisti si Contravenienti.
- **Control Date**: Modificarea cuantumului amenzilor si semnarea digitala a rapoartelor.
- **Solutionare Contestatii**: Vizualizarea cererilor depuse de cetateni si decizia finala (Aprobata/Respinsa).

### 2. Rol: Politist
- **Operatiuni de Teren**: Cautare contravenienti dupa CNP si vizualizarea istoricului auto.
- **Emitere Amenzi**: Crearea de procese verbale cu selectarea tipului de contraventie din Enum.
- **Evidenta Auto**: Inregistrarea vehiculelor noi pe numele unui proprietar existent in sistem.

### 3. Rol: Contravenient (Cetatean)
- **Vizualizare**: Acces securizat la lista personala de amenzi si statusul acestora.
- **Plata Online**: Simulare procesare plata (integrala sau partiala) cu actualizarea automata a datoriei.
- **Contestatii**: Depunerea contestatiilor cu motivare si verificarea automata a termenului legal de 30 de zile.

## Date de Test (Credentials)

---
Sistemul porneste cu date pre-generate pentru testare rapida:

| Rol | Email | Parola |
| :--- | :--- | :--- |
| **Admin** | admin@sistem.ro | admin123 |
| **Politist** | popescu.ion@politia.ro | pol1 |
| **Cetatean** | andrei.ionescu@gmail.com | parola0 |

## Tehnologii Utilizate
- **Java SE** (Standard Edition)
- **Arhitectura Layered**
- **Java Time API** (pentru gestionarea termenelor legale)
- **File I/O** (pentru generarea rapoartelor fizice)