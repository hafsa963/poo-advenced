package Vehicule;

public class Vehicule {
    String nom;
    double prix;

    public Vehicule() {

    }

    public void  emettreSon(){

         System.out.println("Le véhicule émet un son inconnu.");
    }

    public void  afficherInformations(){

        System.out.println("informations de cette vehicule :  le nom est" +nom +"le prix est "+prix);

    }

    public Vehicule(String nom, double prix) {
        this.nom = nom;
        this.prix = prix;
    }

    @Override
    public String toString() {
        return "Vehicule{" +
                "nom='" + nom + '\'' +
                ", prix=" + prix +
                '}';
    }
}
