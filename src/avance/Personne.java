package avance;

public class Personne {

    private String nom;
    private String Prenom;
    private String email;
    private String tel;
    private String age;

     public  Personne(String nom, String prenom, String email, String tel, String age) {
        this.nom = nom;
        Prenom = prenom;
        this.email = email;
        this.tel = tel;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Personne{" +
                "nom='" + nom + '\'' +
                ", Prenom='" + Prenom + '\'' +
                ", email='" + email + '\'' +
                ", tel='" + tel + '\'' +
                ", age='" + age + '\'' +
                '}';
    }

}
