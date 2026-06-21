public class Proces{
    public static int odliczanie = 1;//odliczanie potrzebne do charakterystyki ID
    public int PID;//ID procesu
    public int czasPrzybycia;//określa ms programu, w której proces dołącza do kolejki wykonywania
    public int czasProcesowania;//potrzebna ilość taktów do przeprocesowania procesu
    public int czasOczekiwania;//wartość charakterystyczna dla każdego procesu, przydzielana w trakcie trwania algorytmu, potrzebna do określenia średniego czasu oczekiwania.
    public int odwolanieStrony;//wartość definiująca do której strony pamięci RAM dany proces się odwołuje
    public Proces (int cPrzybycia,int cProcesowania,int oStrony) {
    this.czasPrzybycia = cPrzybycia;
    this.czasProcesowania = cProcesowania;
    this.odwolanieStrony = oStrony;
    this.czasOczekiwania = 0;
    this.PID = odliczanie;
    odliczanie+=1;
    }
    public Proces (Proces proces) {
        this.czasPrzybycia = proces.czasPrzybycia;
        this.czasProcesowania = proces.czasProcesowania;
        this.odwolanieStrony = proces.odwolanieStrony;
        this.czasOczekiwania = 0;
        this.PID = proces.PID;
    }
}
