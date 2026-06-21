import java.io.PrintWriter;
import java.util.Scanner;
import java.util.InputMismatchException;
public class Main{
    public static void main(String[] args) {
        interfejsUzytkownika();
        zapisProcesow(GeneratorProcesow.Procesytxt());
    }
    //metoda zapisuje listę procesów wraz z ich specyfikacją do pliku tekstowego dla podglądu.
    public static void interfejsUzytkownika() {
        Scanner scaner = new Scanner(System.in);
        System.out.println("Wybierz algorytmy do przeprowadzenia symulacji:\n" +
                "(1)FCFS + SJF\n" + "(2)LFU + MFU");
        System.out.print("\n---> ");
        int liczba1 = scaner.nextInt();
        if (liczba1 == 1) {
            FCFS.modulFCFS();
            SJF.modulSJF();
        } else if (liczba1 == 2) {
            LFU.modulLFU();
            MFU.modulMFU();
        }
    }
    public static void zapisProcesow (String a){
        try {
            PrintWriter out = new PrintWriter("Procesy.txt");
            out.println(a);
            out.close();
        } catch (Exception exception) {
            System.out.println("Zapis do pliku nie powdiódł się.");
        }
    }
}

