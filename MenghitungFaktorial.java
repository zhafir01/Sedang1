package UKL;

import java.util.Scanner;

public class MenghitungFaktorial {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int angka;
        int faktorial = 1;

        System.out.print("Masukkan bilangan bulat positif: ");
        angka = input.nextInt();

        // Menghitung faktorial
        for (int i = 1; i <= angka; i++) {
            faktorial = faktorial * i;
        }

        System.out.println("Faktorial dari " + angka + " adalah: " + faktorial);
        
    }
}

