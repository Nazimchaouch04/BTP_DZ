import java.util.ArrayList;

public class Chantier {
    private int id;
    private String nom;
    private String lieu;
    private double budget;
    private String etat; // Prévu, En cours, Terminé
    private ArrayList<Employe> employes;
    private ArrayList<Materiel> materiels;

    public Chantier(int id, String nom, String lieu, double budget, String etat) {
        this.id = id;
        this.nom = nom;
        this.lieu = lieu;
        this.budget = budget;
        this.etat = etat;
        this.employes = new ArrayList<>();
        this.materiels = new ArrayList<>();
    }

    public int getId() { return id; }

    public void ajouterEmploye(Employe e) {
        employes.add(e);
    }

    public void ajouterMateriel(Materiel m) {
        materiels.add(m);
    }

    public void afficherInfos() {
        System.out.println("=== Chantier #" + id + " ===");
        System.out.println("Nom: " + nom + " | Lieu: " + lieu + " | Budget: " + budget + " | État: " + etat);
        System.out.println("Employés affectés:");
        for (Employe e : employes) {
            System.out.println("  - " + e.getNom());
        }
        System.out.println("Matériels affectés:");
        for (Materiel m : materiels) {
            System.out.println("  - " + m.getNom());
        }
    }
}
