import java.util.*;

public class MFU {
    public static int czasSymulacji = 0;
    public static int iloscBledow = 0;
    public static String raport;
    public static Map<Karta, Proces> karty = utworzenieKart(); //Mapa zawierająca zbiór elementów <Karta Procesora(k),Proces(v)>
    public static ArrayList<Proces> kolejkaProcesow = new ArrayList<>();
    public static ArrayList<Proces> listaProcesow = kopiaProcesow();
    public static ArrayList<Proces>kopiaProcesow(){
        ArrayList<Proces> noweProcesy = new ArrayList<>(GeneratorProcesow.wygenerowaneProcesy.size());
        for (Proces proces : GeneratorProcesow.wygenerowaneProcesy) {
            noweProcesy.add(new Proces(proces));
        }
    return noweProcesy;}

    public static void algorytmMFU() {
        //Główny warunek trwania symulacji
        while (czasSymulacji <= Procesor.MAKSYMALNYWARUNKOWYLIMITCZASU || !kolejkaProcesow.isEmpty()) {
            czasSymulacji++;//wykonany takt (podstawowy)
            Iterator<Proces> iteratorDodawaniaDoProc = listaProcesow.iterator();
            //Pętla poniżej odpowiada za dołączanie nowych procesow wraz z upływem czasu
            while (iteratorDodawaniaDoProc.hasNext()) {
                Proces wygenerowanyproces = iteratorDodawaniaDoProc.next();
                if (wygenerowanyproces.czasPrzybycia == czasSymulacji) {
                    kolejkaProcesow.add(wygenerowanyproces);
                }
            }
            //warunek poniżej aktywuje algorytm kiedy pojawi się nowy proces do zadysponowania
            if (!kolejkaProcesow.isEmpty()) {
                //Pierwszy etap: sprawdzam czy każda strona ma już przypisany proces,jeśli nie to go dopiero dodajemy
                for (Karta karta : karty.keySet()) {
                    //powyżej iteruje po wszystkich kartach dostępnych w procesorze
                    // Pierwszy etap: sprawdzam czy ich wartości mają przypisany już proces
                    if (karty.get(karta) == null) {
                        //przypisujemy stronie pierwszy proces
                        karty.put(karta, kolejkaProcesow.get(0));
                        //przypisuję czas w którym proces połączył się z kartą
                        karta.czasDoloczeniaDoKarty = czasSymulacji;
                        //przypisuje danej karcie aktualnie wykonywaną strone
                        karta.wykonywanaStrona = kolejkaProcesow.get(0).odwolanieStrony;
                        //zliczanie częstotliwości odwoływania do strony
                        karta.czestotliwoscWyst++;
                        //usuwamy proces z kolejki
                        kolejkaProcesow.remove(0);
                        //zliczamy błąd strony
                        iloscBledow++;
                        break;}
                    //Drugi etap: sprawdzam czy nowy przychodzący proces odwołuje się do strony która znajduje się już w pamięci czy nie
                    //1 - odwoływana strona znajduje się już w jednej z kart
                    else if (karta.wykonywanaStrona == kolejkaProcesow.get(0).odwolanieStrony) {
                        karta.czestotliwoscWyst++;
                        kolejkaProcesow.remove(0);
                        break;}
                    //2 - odwoływana strona NIE znajduje się w żadnej z kart, więc trzeba nią zastąpić tę która się powtarza najrzadziej
                    else {
                        //Znajdujemy najmniejszą możliwą liczbę odwołań do strony dla danej karty
                        int najmniejszaLiczbaPowtorzen = Integer.MAX_VALUE;//zmienna potrzebna przy późniejszym porównywaniu wartości
                        najmniejszaLiczbaPowtorzen = Math.min(najmniejszaLiczbaPowtorzen,karta.czestotliwoscWyst);
                        //tworze liste w której będą się znajdować karty o najmniejszej liczbie wystąpień stron
                        List<Karta> kartyNajczesciejPowtarzane = new ArrayList<>();
                        //wybieramy te karty, które mają najrzadziej powtarzający się proces
                        if(karta.czestotliwoscWyst == najmniejszaLiczbaPowtorzen){
                            kartyNajczesciejPowtarzane.add(karta);//dodawanie karty do listy
                        }
                        if (kartyNajczesciejPowtarzane.size() == 1) {
                            //jeśli istnieje jedna karta o najmniejszej ilości powtórzeń to zostanie ona wybrana do zamiany
                            //resetujemy licznik powtórzeń dla danej karty
                            kartyNajczesciejPowtarzane.get(0).czestotliwoscWyst = 0;
                            //przypisuje stronie pierwszy proces
                            karty.put(karta, kolejkaProcesow.get(0));
                            //przypisuję czas w którym proces połączył się z kartą
                            karta.czasDoloczeniaDoKarty = czasSymulacji;
                            //przypisuje danej karcie aktualnie wykonywaną strone
                            karta.wykonywanaStrona = kopiaProcesow().get(0).odwolanieStrony;
                            //usuwamy proces z kolejki
                            kolejkaProcesow.remove(0);
                            //zliczamy błąd strony
                            iloscBledow++;
                            break;}
                        else if(kartyNajczesciejPowtarzane.size() > 1){
                            //jeśli istnieje wiele kart o najmniejszej ilości powtórzeń przechodzimy do algorytmu FIFO
                            //kolekcja kart została posortowana elementami od jamniejszego do największego
                            Collections.sort(kartyNajczesciejPowtarzane, Comparator.comparingInt(k -> k.czasDoloczeniaDoKarty));
                            //teraz powtarzamy procesy zachodzące przy zamianie kart jak w pierwszym ifie:
                            kartyNajczesciejPowtarzane.get(kartyNajczesciejPowtarzane.size()-1).czestotliwoscWyst = 0;
                            karty.put(karta, kolejkaProcesow.get(0));
                            karta.czasDoloczeniaDoKarty = czasSymulacji;
                            karta.wykonywanaStrona = kolejkaProcesow.get(0).odwolanieStrony;
                            kolejkaProcesow.remove(0);
                            iloscBledow++;
                        }
                        break;}
                }
            }
        }
    }
    public static Map<Karta, Proces> utworzenieKart(){
        Map<Karta, Proces> pusteStrony = new HashMap<>();
        for (int i = 0; i < Procesor.LICZBAKART; i++) {
            Karta strona = new Karta();
            pusteStrony.put(strona, null);
        }
        return pusteStrony;}
    static void generowanieRaportuMFU(){
        StringBuilder stringbuilder = new StringBuilder();
        stringbuilder.append("Algorytm MFU");
        stringbuilder.append("\n");
        stringbuilder.append("Liczba bledow zastepowania: ");
        stringbuilder.append(iloscBledow);
        stringbuilder.append("\n");
        raport = stringbuilder.toString();
        System.out.println(raport);
    }
    public static void modulMFU(){
        algorytmMFU();
        generowanieRaportuMFU();
    }
}
