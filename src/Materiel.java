public class Materiel {
    private int id;
    private String nom;
    private String type;
    private String etat; // Disponible, En panne, Utilisé

    public Materiel(int id, String nom, String type, String etat) {
        this.id = id;
        this.nom = nom;
        this.type = type;
        this.etat = etat;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }

    public void afficherInfos() {
        System.out.println("Matériel #" + id + " - " + nom + " | Type: " + type + " | État: " + etat);
    }
}
