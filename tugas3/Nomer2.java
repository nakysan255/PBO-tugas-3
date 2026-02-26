package com.mycompany.tugas3;
import java.util.Scanner;

public class Nomer2{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan batasAwal: ");
        int batasAwal = sc.nextInt();

        System.out.print("Masukkan batasAkhir: ");
        int batasAkhir = sc.nextInt();

        int jumlah = 0;

        System.out.print("Bilangan genap: ");
        for (int i = batasAwal; i <= batasAkhir; i++) {
            if (i % 2 == 0) {
                jumlah += i;
                System.out.print(i + " ");
            }
        }

        System.out.println();
        System.out.println("Jumlah deret bilangan genap = " + jumlah);

        sc.close();
    }
}