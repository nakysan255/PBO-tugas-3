package com.mycompany.tugas3;
import java.util.Scanner;

public class Nomer1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan nilai N: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println(i + ". Saya senang belajar bahasa Java");
        }

        sc.close();
    }
}