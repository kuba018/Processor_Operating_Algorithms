import java.util.*;

public class SJF {
    //zmienna statyczna przechowująca zapis wyliczonych specyfikacji symulacji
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
    public static void AlgorytmSJF(){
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
                //fragment poniżej odpowiada za sortowanie listy pod względem długości pracy jej elementów.
                Proces pierwszyproces = kolejkaProcesow.get(0);//przypisuje  pierwszemu elementowi prawo do pracy procesora
                sortujczasProcesowania(kolejkaProcesow);//sortuje reszte elementów
                listaProcesow.remove(listaProcesow.indexOf(pierwszyproces));
                //przywracam pierwszemu elementowi jego miejsce w kolejce
                listaProcesow.add(0,pierwszyproces);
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
    public static void generowanieRaportuSJF(){
        StringBuilder stringbuilder = new StringBuilder();
        stringbuilder.append("Algorytm SJF");
        stringbuilder.append("\n");
        stringbuilder.append("Czas trwania symulacji: ");
        stringbuilder.append(czasSymulacji);
        stringbuilder.append("\n");
        stringbuilder.append("sredni czas oczekiwania:");
        stringbuilder.append(SrCzasOcz);
        raport = stringbuilder.toString();
        System.out.println(raport);
    }
    public static void modulSJF(){
        AlgorytmSJF();
        liczenieSrCzasuOcz();
        generowanieRaportuSJF();
    }
    //metoda pomocnicza, używana w algorytmie SJF zwiększająca o 1 czas oczekiwania KAŻDEMU elementowi kolejki procesora
    public static void dodawanieCzasuOczekiwania(){
        for (Proces procesKolejki : kolejkaProcesow) procesKolejki.czasOczekiwania++;
    }
    //metoda pomocnicza, używana w algorytmie SJF do sortowania zakolejkowanej listy procesów
    public static void sortujczasProcesowania(List<Proces> sortowanaLista) {
        Collections.sort(sortowanaLista, Comparator.comparingDouble(p -> p.czasProcesowania));
    }
}
