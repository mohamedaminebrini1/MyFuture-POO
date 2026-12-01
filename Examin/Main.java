
public class Main {
    public static void main(String[] args) {

        // PARTIE 1 : Ton code original (inchangé)

        CampagnePub c1 = new CampagnePub("C101", "Orange", 500.0, "Social");
        c1.afficher();
        c1.setid("Amine");
        c1.afficher();
        System.out.println("Cout total: " + c1.calculerCoutTotal() + " DT");

        CampagnePub c2 = new CampagnePub("C102", "Ooredoo");
        c2.afficher();
        System.out.println("nom client : " + c2.getnomClient());
        System.out.println("Cout total: " + c2.calculerCoutTotal() + " DT");


        // PARTIE 2 : Agence Marketing

        System.out.println("\nAgence Marketing");

        AgenceMarketing agence = new AgenceMarketing("Digital Marketing", 5);

        // Creation des campagnes
        CampagnePub c3 = new CampagnePub("C103", "Facebook", 100, "Social");
        CampagnePub c4 = new CampagnePub("C104", "Instagram", 150, "Search");
        CampagnePub c5 = new CampagnePub("C105", "TikTok", 200, "Display");

        // Rendre une campagne inactive
        c4.setEstActive(false);

        // Ajouter les campagnes
        agence.ajouterCampagne(c3);
        agence.ajouterCampagne(c4);
        agence.ajouterCampagne(c5);

        // Afficher toutes les campagnes
        System.out.println("\nListe des campagnes");
        agence.afficherToutesLesCampagnes();

        // Rechercher la premiere campagne inactive
        System.out.println("\nPremiere campagne inactive");

        CampagnePub inactive = agence.rechercherPremiereInactive();

        if (inactive != null) {
            inactive.afficher();
        } else {
            System.out.println("Aucune campagne inactive.");
        }

        // Compter les campagnes jusqu'au plafond
        System.out.println("\nCampagnes jusqu'au plafond");

        int nb = agence.compterCampagnesJusquauPlafond(300);

        System.out.println("Nombre de campagnes retenues : " + nb);
    }
}
