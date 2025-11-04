package KI306.Stebivka.Lab5;

import java.io.*;
import java.util.Scanner;

/**
 * Клас {@code CalcWFio} реалізує збереження та зчитування
 * результатів обчислень у текстовому та двійковому форматах.
 * Також виконує розрахунок через клас {@code Equation}.
 */
public class CalcWFio {

    private double result;

    /**
     * Записує результат обчислення у текстовий файл.
     *
     * @param fName ім'я файлу для запису результату
     * @throws FileNotFoundException якщо файл не знайдено або неможливо створити
     */
    public void writeResTxt(String fName) throws FileNotFoundException {
        PrintWriter f = new PrintWriter(fName);
        f.printf("%f ", result);
        f.close();
    }

    /**
     * Зчитує результат обчислення з текстового файлу.
     *
     * @param fName ім'я файлу для зчитування результату
     */
    public void readResTxt(String fName) {
        try {
            File f = new File(fName);
            if (f.exists()) {
                Scanner s = new Scanner(f);
                result = s.nextDouble();
                s.close();
            } else {
                throw new FileNotFoundException("File " + fName + " not found");
            }
        } catch (FileNotFoundException ex) {
            System.out.print(ex.getMessage());
        }
    }

    /**
     * Записує результат обчислення у двійковий файл.
     *
     * @param fName ім'я файлу для запису результату
     * @throws FileNotFoundException якщо файл не знайдено або неможливо створити
     * @throws IOException           якщо сталася помилка вводу/виводу
     */
    public void writeResBin(String fName) throws FileNotFoundException, IOException {
        DataOutputStream f = new DataOutputStream(new FileOutputStream(fName));
        f.writeDouble(result);
        f.close();
    }

    /**
     * Зчитує результат обчислення з двійкового файлу.
     *
     * @param fName ім'я файлу для зчитування результату
     * @throws FileNotFoundException якщо файл не знайдено
     * @throws IOException           якщо сталася помилка вводу/виводу
     */
    public void readResBin(String fName) throws FileNotFoundException, IOException {
        DataInputStream f = new DataInputStream(new FileInputStream(fName));
        result = f.readDouble();
        f.close();
    }

    /**
     * Виконує обчислення результату на основі введеного значення x.
     * Використовує клас {@code Equation}. У разі помилки виводить прохання ввести інше значення,
     * а також причину помилки.
     *
     * @param x значення, для якого потрібно обчислити результат
     */
    public void calculate_CalcWFio(double x) {
        boolean err = false;
        Scanner i = new Scanner(System.in);
        do {
            try {
                if (err) {
                    err = false;
                    System.out.print("Enter data: ");
                    x = i.nextDouble();
                }
                Equation eq = new Equation();
                result = eq.calculate_Equation(x);
            } catch (CalcException ex) {
                err = true;
                System.out.println(ex.getMessage());}
        }
        while(err);
    }


    /**
     * Повертає збережений результат обчислення.
     *
     * @return значення результату
     */
    public double getResult() {
        return result;
    }
}
