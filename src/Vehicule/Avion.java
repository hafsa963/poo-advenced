package Vehicule;

public class Avion extends Vehicule{
    String compagnie;
    double vitesseMax;

    public Avion(String nom, double prix, String compagnie, double vitesseMax) {
        super(nom, prix);
        this.compagnie = compagnie;
        this.vitesseMax = vitesseMax;
    }

    @Override
    public void  emettreSon(){
        System.out.println("L'avion\n" +
                "    fait un bruit de moteur puissant.");
    }
    public void  afficherInformations(){

        System.out.println("informations de cette Avion :  " +super.toString() +"le compagnie est "+ compagnie +"le vitesse max est "+vitesseMax);

    }

}

