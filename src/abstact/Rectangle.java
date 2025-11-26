package abstact;

public class Rectangle extends  Figure{

    double longeur_rectancle;
    double largeur_rectancle;

    public Rectangle(String nom, double longeur_rectancle, double largeur_rectancle) {
        super(nom);
        this.longeur_rectancle = longeur_rectancle;
        this.largeur_rectancle = largeur_rectancle;
    }

    @Override
    public double calculerAire() {
        return longeur_rectancle * largeur_rectancle;
    }
    @Override
    public  double calculerPerimetre(){
        return (2 * (longeur_rectancle + largeur_rectancle));
    }
}
