package model;

public class Client {
    private String id;
    private String nom;
    private String email;

    /**
     * reformater : ctrl+alt+l
     * autocompletion = ctrl+espace
     * Constructeur
     *
     * @param id
     * @param nom
     * @param email
     */
    public Client(String id, String nom, String email) {
        this.id = id;
        this.nom = nom;
        this.email = email;


    }

    // Get uniquement un client ne change pas chaque seconde
    public String getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getEmail() {
        return email;
    }
}

