package main.java.ro.proiect.amenzi.model;

public abstract class Utilizator {
    private Integer id;
    private String email;
    private String parola;

    public Utilizator() {
    }

    public Utilizator(Integer id, String email, String parola) {
        this.id = id;
        this.email = email;
        this.parola = parola;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getParola() {
        return parola;
    }

    public void setParola(String parola) {
        this.parola = parola;
    }

    public boolean autentificare(String emailIntrodus, String parolaIntrodusa) {
        return this.email.equals(emailIntrodus) && this.parola.equals(parolaIntrodusa);
    }

    public void deconectare() {
        System.out.println("Utilizatorul " + this.email + " s-a deconectat.");
    }
}