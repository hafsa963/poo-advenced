package abstact;

public abstract  class Figure {
        protected String nom;


    public abstract double  calculerAire() ;
    public abstract double calculerPerimetre();


    public void afficherDetails() {
        System.out.println("Nom : " + nom);
    }

    public Figure(String nom) {
        this.nom = nom;
    }

    @Override
    public String toString() {
        return "Figure{" +
                "nom='" + nom + '\'' +
                '}';
    }
}
