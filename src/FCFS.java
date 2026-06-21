import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class FCFS {
    //Dane
    public static String raport;
    public static int czasSymulacji = 0;
    public static int lacznyCzasOcz = 0;
    public static double SrCzasOcz = 0;
    public static ArrayList<Proces> kolejkaProcesow = new ArrayList<>();
    public static ArrayList<Proces> listaProcesow = kopiaProcesow();
    //Metody
    public static ArrayList<Proces>kopiaProcesow(){
        ArrayList<Proces> noweProcesy = new ArrayList<>(GeneratorProcesow.wygenerowaneProcesy.size());
        for (Proces proces : GeneratorProcesow.wygenerowaneProcesy) {
            noweProcesy.add(new Proces(proces));
        }
        return noweProcesy;}
    public static void AlgorytmFCFS(){
        //Główna pętla
        while(czasSymulacji <= Procesor.MAKSYMALNYWARUNKOWYLIMITCZASU || !kolejkaProcesow.isEmpty()){ //Główny warunek trwania symulacji
            czasSymulacji++;//wykonany takt (podstawowy)
            dodawanieCzasuOczekiwania();//procesy w kolejce mają zwiększony czas oczekiwania
            //Sprawdzanie czy pojawił się nowy proces do dołączenia do kolejki
            Iterator <Proces> iteratorDodawaniaDoKol = listaProcesow.iterator();
            //Pętla poniżej odpowiada za dołączanie nowych elementów wraz z upływem czasu
            while(iteratorDodawaniaDoKol.hasNext()) {
                Proces wygenerowanyproces = iteratorDodawaniaDoKol.next();
                if (wygenerowanyproces.czasPrzybycia == czasSymulacji){
                    kolejkaProcesow.add(wygenerowanyproces);//Dodawanie kolejnych elementów do kolejki procesora nie wymaga poświęcania na to taktu procesora
                }
            }
            //Wykonanie operacji na procesie przez procesor
            if(!kolejkaProcesow.isEmpty()){
                Proces pierwszyproces = kolejkaProcesow.get(0);
                pierwszyproces.czasProcesowania--;   //zmniejszenie pozostałego czasu procesowania procesu o 1
                pierwszyproces.czasOczekiwania--;//Rekompensata zwiększonego czasu oczekiwania z funkcji wyżej (pierwszy proces nie czeka)
                if(pierwszyproces.czasProcesowania == 0){
                    pierwszyproces.czasOczekiwania++;//jednorazowe dodanie czas oczekiwania jako rekompensata
                    //za odjęcie tego czasu przy usuwaniu procesu
                    kolejkaProcesow.remove(pierwszyproces);
                }
            }
        }
    }
    public static void liczenieSrCzasuOcz() {
        Iterator <Proces> iterator = listaProcesow.iterator();
        while(iterator.hasNext()) {
            Proces proces = iterator.next();
            lacznyCzasOcz += proces.czasOczekiwania;
        }
            SrCzasOcz=lacznyCzasOcz/listaProcesow.size();
    }
    public static void generowanieRaportuFCFS(){
        StringBuilder stringbuilder = new StringBuilder();
        stringbuilder.append("Algorytm FCFS");
        stringbuilder.append("\n");
        stringbuilder.append("Czas trwania symulacji: ");
        stringbuilder.append(czasSymulacji);
        stringbuilder.append("\n");
        stringbuilder.append("sredni czas oczekiwania:");
        stringbuilder.append(SrCzasOcz);
        raport = stringbuilder.toString();
        System.out.println(raport);
    }
    public static void modulFCFS(){
        AlgorytmFCFS();
        liczenieSrCzasuOcz();
        generowanieRaportuFCFS();
    }
    //metoda pomocnicza, używana w algorytmie FCFS zwiększająca o 1 czas oczekiwania KAŻDEMU elementowi kolejki procesora
    public static void dodawanieCzasuOczekiwania(){
        Iterator<Proces> iteratorProcesowKolejki = kolejkaProcesow.iterator();
        while(iteratorProcesowKolejki.hasNext()){
            Proces procesKolejki = iteratorProcesowKolejki.next();
            procesKolejki.czasOczekiwania++;
        }
    }
}
