public class Main {
    public static void main(String[] args) {

        Gvozdik gvozdik = new Gvozdik("Гвоздик", Person.Mood.HAPPY);
        Comendant comendant = new Comendant("Комендант", Person.Mood.CALM);

        backet backet = new backet();
        backet.addProduct("носки");
        backet.addProduct("рубашка");

        gvozdik.shame();
        comendant.fear();
        while(gvozdik.mood != Person.Mood.SAD){
            System.out.println("День " + gvozdik.day + ".");
            gvozdik.thing_to_do();
            gvozdik.contact(backet);
            gvozdik.sociality(comendant);
            comendant.nerveous(gvozdik);
            if (gvozdik.mood != Person.Mood.SAD){
                comendant.thing_to_do();
            }
        }
        System.out.println("Гвоздик уходит, понурив голову.");
        System.out.println("Через некоторое время Гвоздика увидели на реке. Он сидел на берегу в одних трусиках и стирал свою одежду.");
    }
}