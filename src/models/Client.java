package models;

public class Client {

    private int codeClient;
    private String nom;
    private String prenom;
    private String telephone;
    private String courriel;
    private String nip;

    private boolean bloque;
    private int tentatives;

    public Client(int codeClient, String nom, String prenom,
                  String telephone, String courriel, String nip) {

        this.codeClient = codeClient;
        this.nom = nom;
        this.prenom = prenom;
        this.telephone = telephone;
        this.courriel = courriel;
        this.nip = nip;

        this.bloque = false;
        this.tentatives = 0;
    }

    // ------ AUTHENTIFICATION ------
    public boolean authentifier(int code, String nipSaisi) {

        if (bloque) {
            return false;
        }

        if (this.codeClient == code && this.nip.equals(nipSaisi)) {
            tentatives = 0;
            return true;
        }

        tentatives++;

        if (tentatives >= 3) {
            bloque = true;
        }

        return false;
    }

    // ------ GETTERS ------
    public int getCodeClient() {
        return codeClient;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getTelephone() {
        return telephone;
    }

    public String getCourriel() {
        return courriel;
    }

    public boolean isBloque() {
        return bloque;
    }

    // ------ BLOQUER / DÉBLOQUER ------
    public void bloquer() {
        bloque = true;
    }

    public void debloquer() {
        bloque = false;
        tentatives = 0;
    }

    // ------ AFFICHAGE ------
    @Override
    public String toString() {
        return "Client{" +
                "codeClient=" + codeClient +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", telephone='" + telephone + '\'' +
                ", courriel='" + courriel + '\'' +
                ", bloque=" + bloque +
                '}';
    }
}