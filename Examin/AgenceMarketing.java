
public class AgenceMarketing {

    private String nomAgence;
    private CampagnePub[] catalogue;
    private int nbCampagnes;

    // Constructeur
    public AgenceMarketing(String nomAgence, int capaciteMax) {
        this.nomAgence = nomAgence;
        this.catalogue = new CampagnePub[capaciteMax];
        this.nbCampagnes = 0;
    }

    // 1. Ajouter une campagne
    public boolean ajouterCampagne(CampagnePub c) {
        if (nbCampagnes < catalogue.length) {
            catalogue[nbCampagnes] = c;
            nbCampagnes++;
            return true;
        } else {
            System.out.println("Erreur : catalogue plein !");
            return false;
        }
    }

    // 2. Rechercher la première campagne inactive
    public CampagnePub rechercherPremiereInactive() {
        int i = 0;

        while (i < nbCampagnes) {
            if (catalogue[i].getestActive() == false) {
                return catalogue[i];
            }
            i++;
        }

        return null;
    }

    // 3. Compter les campagnes jusqu'au plafond
    public int compterCampagnesJusquauPlafond(double plafondTotal) {
        int i = 0;
        double cumul = 0;

        if (nbCampagnes == 0) {
            return 0;
        }

        do {
            cumul += catalogue[i].calculerCoutTotal();
            i++;

        } while (cumul <= plafondTotal && i < nbCampagnes);

        if (cumul > plafondTotal) {
            i--;
        }

        return i;
    }

    // 4. Afficher toutes les campagnes
    public void afficherToutesLesCampagnes() {
        for (int i = 0; i < nbCampagnes; i++) {
            catalogue[i].afficher();
        }
    }
}
