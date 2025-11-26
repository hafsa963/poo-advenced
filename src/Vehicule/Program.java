package Vehicule;

public class Program {

    public static void main(String[] args) {
        Vehicule v1 = new Vehicule("mercedese ",880000.30);
        Moto M1 = new Moto("YAMAHA ",160,"yamaha 123",1233.99);
        Voiture vr1 = new Voiture("BMW ",1880000,"model 2024","2024");
        Avion A1 = new Avion("xwze 457",1880000,"Safran",56677.12);

        v1.emettreSon();
        M1.emettreSon();
        vr1.emettreSon();
        A1.emettreSon();


        v1.afficherInformations();
        M1.afficherInformations();
        vr1.afficherInformations();
        A1.afficherInformations();




    }

}
