package avance;

public class Main {
    public static void main(String[] args) {

        Adherent A1 = new Adherent("ayman","berada","ayman99@gmail.com","1222298775","30",457);
        Auteur auteur = new Auteur("reda","tazi","ayman99@gmail.com","12345678","30",877);
        Livre l1 = new Livre(223,"clean code ",auteur);

       System.out.println("les information dun Adherent "+A1.toString());
        System.out.println("les information dun livre "+l1.toString());

    }

}
