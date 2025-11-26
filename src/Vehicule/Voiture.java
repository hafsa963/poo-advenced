package Vehicule;

public class Voiture extends Vehicule{
    String modele;
    String annee;



    @Override
    public void  emettreSon(){
        System.out.println("Le véhicule émet un son inconnuLa voiture vrombit.");
    }

    public Voiture(String nom, double prix, String modele, String annee) {
        super(nom, prix);
        this.modele = modele;
        this.annee = annee;
    }

    public void  afficherInformations(){

        System.out.println("informations de cette Voiture :  le nom est" +super.toString() + "le model"+ modele +"lannee est "+annee);

    }
}
