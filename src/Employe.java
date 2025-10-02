public class Employe {
    private int id;
    private String nom;
    private String poste;
    private double salaire;

    public Employe(int id, String nom, String poste, double salaire) {
        this.id = id;
        this.nom = nom;
        this.poste = poste;
        this.salaire = salaire;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }

    public void afficherInfos() {
        System.out.println("Employé #" + id + " - " + nom + " | Poste: " + poste + " | Salaire: " + salaire);
    }
}
