package com.mycompany.tugas3;
import java.util.Scanner;

public class Nomer3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan bilangan a: ");
        int a = sc.nextInt();

        System.out.print("Masukkan bilangan b: ");
        int b = sc.nextInt();

        int x = a, y = b;

        // Algoritma Euclidean
        while (y != 0) {
            int sisa = x % y;
            x = y;
            y = sisa;
        }

        System.out.println("PBT dari " + a + " dan " + b + " = " + x);

        sc.close();
    }
}