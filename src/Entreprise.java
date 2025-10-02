import java.util.ArrayList;

public class Entreprise {
    private String nom;
    private ArrayList<Employe> employes;
    private ArrayList<Materiel> materiels;
    private ArrayList<Chantier> chantiers;

    public Entreprise(String nom) {
        this.nom = nom;
        this.employes = new ArrayList<>();
        this.materiels = new ArrayList<>();
        this.chantiers = new ArrayList<>();
    }

    public void ajouterEmploye(Employe e) {
        employes.add(e);
    }

    public void ajouterMateriel(Materiel m) {
        materiels.add(m);
    }

    public void ajouterChantier(Chantier c) {
        chantiers.add(c);
    }

    public Employe getEmployeById(int id) {
        for (Employe e : employes) if (e.getId() == id) return e;
        return null;
    }

    public Materiel getMaterielById(int id) {
        for (Materiel m : materiels) if (m.getId() == id) return m;
        return null;
    }

    public Chantier getChantierById(int id) {
        for (Chantier c : chantiers) if (c.getId() == id) return c;
        return null;
    }

    public void afficherEmployes() {
        for (Employe e : employes) e.afficherInfos();
    }

    public void afficherMateriels() {
        for (Materiel m : materiels) m.afficherInfos();
    }

    public void afficherChantiers() {
        for (Chantier c : chantiers) c.afficherInfos();
    }
}
