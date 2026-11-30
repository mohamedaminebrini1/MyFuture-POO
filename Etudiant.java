import java.util.Scanner;

public class Etudiant {

    String code;
    String nom;
    String prenom;
    String ville;
    int age;

    // Constructeur
    public Etudiant(String code, String nom, String prenom, String ville, int age) {
        this.code = code;
        this.nom = nom;
        this.prenom = prenom;
        this.ville = ville;
        this.age = age;
    }

    // Getters
    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    // Setters
    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    // Afficher les informations
    public void afficher() {
        System.out.println("Code : " + code);
        System.out.println("Nom : " + nom);
        System.out.println("Prenom : " + prenom);
        System.out.println("Ville : " + ville);
        System.out.println("Age : " + age);
    }

    // Saisir un étudiant
    public static Etudiant saisir(Scanner sc) {

        System.out.print("Code : ");
        String code = sc.nextLine();

        System.out.print("Nom : ");
        String nom = sc.nextLine();

        System.out.print("Prenom : ");
        String prenom = sc.nextLine();

        System.out.print("Ville : ");
        String ville = sc.nextLine();

        System.out.print("Age : ");
        int age = sc.nextInt();
        sc.nextLine();

        return new Etudiant(code, nom, prenom, ville, age);
    }

    // Afficher la note maximale
    public static void afficherMax(double[] notes) {

        double max = notes[0];

        for (int i = 1; i < notes.length; i++) {
            if (notes[i] > max) {
                max = notes[i];
            }
        }

        System.out.println("La note maximale est : " + max);
    }

    // Main
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Etudiant e1 = saisir(sc);
        Etudiant e2 = saisir(sc);
        Etudiant e3 = saisir(sc);

        // Affichage des étudiants
        System.out.println("\nListe des etudiants :");

        e1.afficher();
        e2.afficher();
        e3.afficher();

        // Appel des getters
        System.out.println("\nAppel des getters :");

        System.out.println("Nom de e1 : " + e1.getNom());
        System.out.println("Prenom de e1 : " + e1.getPrenom());

        System.out.println("Nom de e2 : " + e2.getNom());
        System.out.println("Prenom de e2 : " + e2.getPrenom());

        System.out.println("Nom de e3 : " + e3.getNom());
        System.out.println("Prenom de e3 : " + e3.getPrenom());

        // Appel des setters
        System.out.println("\nAppel des setters :");

        e1.setNom("Ahmed");
        e1.setPrenom("Ali");

        e2.setNom("Sami");
        e2.setPrenom("Mohamed");

        e3.setNom("Amine");
        e3.setPrenom("Youssef");

        System.out.println("\nApres modification :");

        System.out.println("Etudiant 1 : " + e1.getNom() + " " + e1.getPrenom());
        System.out.println("Etudiant 2 : " + e2.getNom() + " " + e2.getPrenom());
        System.out.println("Etudiant 3 : " + e3.getNom() + " " + e3.getPrenom());

        double[] notes = {10, 13.5, 11};

        System.out.println("\nLes notes des etudiants :");

        for (int i = 0; i < notes.length; i++) {
            System.out.println("Etudiant " + (i + 1) + " : " + notes[i]);
        }

        afficherMax(notes);

        sc.close();
    }
}