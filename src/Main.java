import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Entreprise entreprise = new Entreprise("BTP-DZ");

        int choix;
        do {
            System.out.println("\n=== MENU ENTREPRISE TRAVAUX PUBLICS ===");
            System.out.println("1. Ajouter un employé");
            System.out.println("2. Ajouter un matériel");
            System.out.println("3. Ajouter un chantier");
            System.out.println("4. Affecter employé à chantier");
            System.out.println("5. Affecter matériel à chantier");
            System.out.println("6. Lister employés");
            System.out.println("7. Lister matériels");
            System.out.println("8. Lister chantiers");
            System.out.println("9. Quitter");
            System.out.print("Choix: ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {
                case 1:
                    System.out.print("ID employé: "); int idE = sc.nextInt(); sc.nextLine();
                    System.out.print("Nom: "); String nomE = sc.nextLine();
                    System.out.print("Poste: "); String poste = sc.nextLine();
                    System.out.print("Salaire: "); double sal = sc.nextDouble();
                    entreprise.ajouterEmploye(new Employe(idE, nomE, poste, sal));
                    break;

                case 2:
                    System.out.print("ID matériel: "); int idM = sc.nextInt(); sc.nextLine();
                    System.out.print("Nom: "); String nomM = sc.nextLine();
                    System.out.print("Type: "); String type = sc.nextLine();
                    System.out.print("État: "); String etat = sc.nextLine();
                    entreprise.ajouterMateriel(new Materiel(idM, nomM, type, etat));
                    break;

                case 3:
                    System.out.print("ID chantier: "); int idC = sc.nextInt(); sc.nextLine();
                    System.out.print("Nom: "); String nomC = sc.nextLine();
                    System.out.print("Lieu: "); String lieu = sc.nextLine();
                    System.out.print("Budget: "); double budget = sc.nextDouble(); sc.nextLine();
                    System.out.print("État: "); String etatC = sc.nextLine();
                    entreprise.ajouterChantier(new Chantier(idC, nomC, lieu, budget, etatC));
                    break;

                case 4:
                    System.out.print("ID chantier: "); int cId = sc.nextInt();
                    System.out.print("ID employé: "); int eId = sc.nextInt();
                    Chantier ch = entreprise.getChantierById(cId);
                    Employe emp = entreprise.getEmployeById(eId);
                    if (ch != null && emp != null) {
                        ch.ajouterEmploye(emp);
                        System.out.println("Employé affecté !");
                    } else {
                        System.out.println("Erreur : chantier ou employé introuvable.");
                    }
                    break;

                case 5:
                    System.out.print("ID chantier: "); int cId2 = sc.nextInt();
                    System.out.print("ID matériel: "); int mId = sc.nextInt();
                    Chantier ch2 = entreprise.getChantierById(cId2);
                    Materiel mat = entreprise.getMaterielById(mId);
                    if (ch2 != null && mat != null) {
                        ch2.ajouterMateriel(mat);
                        System.out.println("Matériel affecté !");
                    } else {
                        System.out.println("Erreur : chantier ou matériel introuvable.");
                    }
                    break;

                case 6:
                    entreprise.afficherEmployes();
                    break;

                case 7:
                    entreprise.afficherMateriels();
                    break;

                case 8:
                    entreprise.afficherChantiers();
                    break;

                case 9:
                    System.out.println("Fin du programme.");
                    break;

                default:
                    System.out.println("Choix invalide.");
            }

        } while (choix != 9);
    }
}
