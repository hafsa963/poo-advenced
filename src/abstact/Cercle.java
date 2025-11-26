package abstact;

public class Cercle  extends Figure {
    double rayon;

    @Override
    public double calculerAire() {
        return Math.PI * rayon * rayon;
    }
  @Override
      public  double calculerPerimetre(){
        return  2 * Math.PI * rayon ;
       }


    public Cercle(String nom, double rayon) {
        super(nom);
        this.rayon = rayon;
    }

    Cercle c1 = new Cercle("cercle1",122.23);

}
