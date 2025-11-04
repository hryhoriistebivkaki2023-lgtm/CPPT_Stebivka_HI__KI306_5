package KI306.Stebivka.Lab5;

import java.io.*;
import java.util.*;
/**Клас {@code CalcWFio} є класом драйвером*/
public class FioApp {

    /**
     *
     * @author Stebivka Hryhorii
     * @param args
     */
    public static void main(String[] args) throws FileNotFoundException, IOException
    {
        // TODO Auto-generated method stub
        CalcWFio obj = new CalcWFio();
        Scanner s = new Scanner(System.in);
        System.out.print("Enter data: ");
        double data = s.nextDouble();
        obj.calculate_CalcWFio(data);
        System.out.println("Result is: " + obj.getResult());
        obj.writeResTxt("textRes.txt");
        obj.writeResBin("BinRes.bin");

        obj.readResBin("BinRes.bin");
        System.out.println("Bin Result is: " + obj.getResult());
        obj.readResTxt("textRes.txt");
        System.out.println("txt Result is: " + obj.getResult());
    }

}