package Vehicule;

public class Moto extends Vehicule{
    String marque;
    double doupuissance;


    public Moto(String nom, double prix, String marque, double doupuissance) {
        super(nom, prix);
        this.marque = marque;
        this.doupuissance = doupuissance;
    }

    @Override
    public void  emettreSon(){
        System.out.println("La moto rugit.");
    }

    public void  afficherInformations(){

        System.out.println("informations de ce Moto : " +super.toString() +"la marque "+ marque +"la puissance  est "+doupuissance);

    }
}
