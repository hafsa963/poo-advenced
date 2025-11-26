package avance;

public class Auteur extends Personne{
    int numAuteur ;

    public Auteur(String nom, String prenom, String email, String tel, String age, int numAuteur) {
        super(nom, prenom, email, tel, age);
        this.numAuteur = numAuteur;
    }
}
