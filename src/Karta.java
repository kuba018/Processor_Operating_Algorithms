public class Karta {
    //Klasa karty odzwierciedla
    public static int licznik = 0;
    public int nrKarty;
    public int wykonywanaStrona;
    public int czestotliwoscWyst;
    public int czasDoloczeniaDoKarty;
    public Karta(){
        this.czestotliwoscWyst = 0;
        this.nrKarty = licznik;
        licznik++;
    }
}
