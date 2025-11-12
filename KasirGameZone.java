/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.kasirgamezone;

import java.util.Scanner;

public class KasirGameZone {

   public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String namaBarang;
        int hargaBarang, jumlahItem, totalSemua = 0;
        double diskon = 0, totalBayar;
        String lanjut;
        String pelanggan;
       

        System.out.println("=== Kasir GameZone ===");
       

        
        do {
            System.out.print("Masukkan nama barang: ");
            namaBarang = input.nextLine();

            System.out.print("Masukkan harga barang: ");
            hargaBarang = input.nextInt();

            System.out.print("Masukkan jumlah barang: ");
            jumlahItem = input.nextInt();
            input.nextLine();
            
            System.out.print("Masukan Nama Pelanggan: ");
            pelanggan = input.nextLine();

            int total = hargaBarang * jumlahItem;
            totalSemua += total;

            System.out.println("Subtotal untuk " + namaBarang + ": Rp " + total);
            System.out.print("Apakah ingin menambah barang lagi? (y/n): ");
            lanjut = input.nextLine();

        } while (lanjut.equalsIgnoreCase("y"));

        
        if (totalSemua >= 200000) {
            diskon = 0.20; 
        } else if (totalSemua >= 100000) {
            diskon = 0.10; 
        }

        totalBayar = totalSemua - (totalSemua * diskon);

        System.out.println("\n=== Struk Pembayaran ===");
        System.out.println("Total Belanja : Rp " + totalSemua);
        System.out.println("Diskon        : " + (diskon * 100) + "%");
        System.out.println("Total Bayar   : Rp " + totalBayar);
        System.out.println ("Nama Pelanggan :" + pelanggan);
        System.out.println("===============================");
        System.out.print("Masukkan uang pembayaran: ");
        double bayar = input.nextDouble();
        System.out.println("Kembalian     : Rp " + (bayar - totalBayar));
        System.out.println("=== Terima Kasih Telah Berbelanja di GameZone! Dapatkan Poin Loyati Anda di Kasir ===");
    }
}
