package avance;

public class Adherent extends Personne {
    int numAdherent;


    public Adherent(String nom, String prenom, String email, String tel, String age, int numAdherent) {
        super(nom, prenom, email, tel, age);
        this.numAdherent = numAdherent;
    }

    @Override
    public String toString() {
        return super.toString() + "Adherent{" +
                "numAdherent=" + numAdherent +
                '}';
    }
}
