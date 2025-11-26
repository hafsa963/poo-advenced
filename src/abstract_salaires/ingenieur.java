package abstract_salaires;

public class ingenieur extends Employe{

    String specialite;

    public ingenieur(String nom, String prenom, String email, String telephone, double salaire, String specialite) {
        super(nom, prenom, email, telephone, salaire);
        this.specialite = specialite;
    }

    @Override
    public double calculerSalire() {
        return super.calculerSalire() + (salaire * 0.15);
    }

    @Override
    public String toString() {
        return "ingenieur{" +
                "specialite='" + specialite + '\'' +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", email='" + email + '\'' +
                ", telephone='" + telephone + '\'' +
                ", salaire=" + salaire +
                '}';
    }
}
