package abstract_salaires;

public class Main {

    public static void main(String[] args) {

        ingenieur ing = new ingenieur("sara","elwari","sara1234@gmail.com","+122341234",54000.00,"software enginer");
        Manager mng = new Manager("riyad","elwari","ryad1234@gmail.com","+122341234",24000.00,"PRODUCTION");

       System.out.println("les information dun ingenieur  "+ ing.toString());
        System.out.println("les information dun Manager  "+  mng.toString());



    }
}
