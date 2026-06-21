import java.util.Random;
import java.util.ArrayList;
import java.util.Iterator;
public class GeneratorProcesow {
    //parametry generatora
    public final static int KONCOWY_CZAS_PRZYJSCIA_PROCESOW = 100;
    public final static int MIN_TAKTOWANIE_PROCESOW = 10;
    public final static int MAX_TAKTOWANIE_PROCESOW = 12;
    public final static int MIN_ILOSC_PROCESOW = 150;
    public final static int MAX_ILOSC_PROCESOW = 150;
    //metoda generująca liczbe definiującą ile wszystkich procesów będzie
    public static int iloscProcesow = generowanieIlosciProcesow();
    //Lista zawierająca wygenerowane elementy o typie "proces
    public static ArrayList<Proces> wygenerowaneProcesy = generowanieProcesow();
    //metoda zwraca wylosowaną z wcześniej ustalonych przedziałów ilość procesów
    static int generowanieIlosciProcesow(){
        Random losowaIloscProcesow = new Random();
        int wygenerowanailoscProcesow = losowaIloscProcesow.nextInt(MAX_ILOSC_PROCESOW - MIN_ILOSC_PROCESOW + 1) + MIN_ILOSC_PROCESOW;
    return wygenerowanailoscProcesow;}

    //metoda generuje Liste elementów o typie "Proces",zawiera wygenerowane procesy które będą użyte przez algorytmy
    public static ArrayList generowanieProcesow(){
        ArrayList<Proces> procesy = new ArrayList<>();
        for (int i = 0;i<iloscProcesow;i++){
            //przypisuje obiektowi atrybut potrzebneTaktowanie
            Random losoweTaktowanieProcesu = new Random();
            int wygenerowaneTaktowanieProcesu = losoweTaktowanieProcesu.nextInt(MAX_TAKTOWANIE_PROCESOW - MIN_TAKTOWANIE_PROCESOW + 1) + MIN_TAKTOWANIE_PROCESOW;
            //przypisuje obiektowi atrybut czasuPrzyjscia
            Random losowyCzasPrzyjsciaProcesow = new Random();
            int wygenerowanyCzasPrzyjsciaProcesow = losowyCzasPrzyjsciaProcesow.nextInt(KONCOWY_CZAS_PRZYJSCIA_PROCESOW)+1;
            //przypisuje obiektowi atrybut odwolania do danej strony
            Random losoweOdwolanieStrony = new Random();
            int wygenerowaneOdowolanieStrony = losoweOdwolanieStrony.nextInt(Procesor.ZAKRESODWOLYWANPROCESOW+1);
            //Tworzenie obiektów
            Proces proces = new Proces(wygenerowanyCzasPrzyjsciaProcesow,wygenerowaneTaktowanieProcesu,wygenerowaneOdowolanieStrony);
            //Dodawania procesów do listy
            procesy.add(proces);
        }
    return procesy;}
    //poniższa metoda zwraca string zawierający komunikat używany do zapisu spisu wykonywanych procesów
    public static String Procesytxt(){
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PID/CzasPrzybycia/CzasProcesowania/OdwolanieStrony:\n");
        Iterator<Proces> iterator = wygenerowaneProcesy.iterator();
        while (iterator.hasNext()){
            Proces proces = iterator.next();
            stringBuilder.append(proces.PID);
            stringBuilder.append("/");
            stringBuilder.append(proces.czasPrzybycia);
            stringBuilder.append("/");
            stringBuilder.append(proces.czasProcesowania);
            stringBuilder.append("/");
            stringBuilder.append(proces.odwolanieStrony);
            stringBuilder.append("\n");
        }
    return stringBuilder.toString();}

}
