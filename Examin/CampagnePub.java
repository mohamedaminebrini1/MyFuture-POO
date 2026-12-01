public class CampagnePub{
    String id;
    String nomClient;
    double budgetBase;
    String typeMedia;
    boolean estActive;


    //partie A
    //getters
    
    public String getid() {
        return id;
    }
    public String getnomClient() {
        return nomClient;
    }
    public String gettypeMedia() {
        return typeMedia;
    }
    public double getbudgetBase() {
        return budgetBase;
    }
    public boolean getestActive() {
        return estActive;
    }

    //setters
    public void setid(String id) {
        this.id = id;
    }
    public void setnomClient(String nomClient) {
        this.nomClient = nomClient;
    }
    public void settypeMedia(String typeMedia) {
        this.typeMedia = typeMedia;
    }
    public void setBudgetBase(double budgetBase) {
        if (budgetBase <= 0.0) {
            System.out.println("le budget doit etre strictement positif");
            this.budgetBase = 100.0;
        } else {
            this.budgetBase = budgetBase;
        }
    }

    public void setEstActive(boolean estActive) {
        this.estActive = estActive;
    }
    //constructeur1
    // partie B
    public CampagnePub(String id, String nomClient, double budgetBase, String typeMedia) {
        this.id = id;
        this.nomClient = nomClient;
        setBudgetBase(budgetBase);
        this.typeMedia = typeMedia;
        this.estActive = true;
    }

    // Constructeur 2
    public CampagnePub(String id, String nomClient) {
        this.id = id;
        this.nomClient=nomClient;
        this.typeMedia = "social";
        setBudgetBase(200.0);
    }

    //methods
    public double calculerCoutTotal() {
    double taux;
    switch (typeMedia) {
        case "Social":
            taux = 1.15;
            break;
        case "Search":
            taux = 1.20;
            break;
        case "Display":
            taux = 1.10;
            break;
        default:
            taux = 1.05;
            break;
    }
    return budgetBase * taux;
    }

    public void afficher() {
        System.out.println("ID: " + id + " Client: " + nomClient + " Media: " + typeMedia+ " Budget Base: " + budgetBase + " DT Coût Total: " + calculerCoutTotal() + " DT  Active: " + estActive);
    }

    
}