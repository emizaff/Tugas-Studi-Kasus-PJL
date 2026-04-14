package main;
import java.util.Scanner;
import model.Elektronik;
import model.Makanan;
import model.Produk;
import repository.ProdukRepository;
import service.ProdukService;
public class Main {
    public static void main(String[] args) {
        //inisialisasi arsitektur
        ProdukRepository produkRepository = new ProdukRepository();
        ProdukService produkService = new ProdukService(produkRepository);
        Scanner scanner = new Scanner(System.in);
        boolean jalan = true;
        //loop menu interaktif
        while (jalan) {
            System.out.println("\n=== Menu Manajemen Toko ===");
            System.out.println("1. Tambah Produk");
            System.out.println("2. Tampilkan Semua Produk");
            System.out.println("3. Cari Produk by Nama");
            System.out.println("4. Tampilkan Produk Mahal");
            System.out.println("5. Tampilkan Nama Produk Unik");
            System.out.println("6. Urutkan Produk Berdasarkan Harga (termurah ke termahal)");
            System.out.println("7. Tampilkan Map Produk (Map ID -> Nama)    ");
            System.out.println("0. Keluar");
            System.out.print("Pilih opsi: ");
            int pilihan = scanner.nextInt();
                scanner.nextLine(); // membersihkan newline
            //routing berdasarkan pilihan
            switch (pilihan) {
                case 1 -> {
                    System.out.print("Pilih jenis produk (1. Elektronik, 2. Makanan): ");
                    int jenis = scanner.nextInt();
                    scanner.nextLine(); // membersihkan newline

                    System.out.print("ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Nama: ");
                    String nama = scanner.nextLine();
                    System.out.print("Harga: ");
                    double harga = scanner.nextDouble();
                    scanner.nextLine(); // membersihkan newline

                    if (jenis == 1) {
                        System.out.print("Merk: ");
                        String merk = scanner.nextLine();
                        System.out.print("Tipe: ");
                        String tipe = scanner.nextLine();
                        produkService.tambahProduk(new Elektronik(id, nama, harga, merk, tipe));
                    } else if (jenis == 2) {
                        System.out.print("Jenis Makanan: ");
                        String jenisMakanan = scanner.nextLine();
                        System.out.print("Tanggal Kadaluarsa (dd-mm-yyyy): ");
                        String tanggalKadaluarsa = scanner.nextLine();
                        produkService.tambahProduk(new Makanan(id, nama, harga, jenisMakanan, tanggalKadaluarsa));
                    } else {
                        System.out.println("Jenis produk tidak valid.");
                    }
                }
                case 2 -> {
                    System.out.println("\n=== DAFTAR SEMUA PRODUK ===");
                    produkService.getSemuaProduk() .forEach(Produk::tampilkanInfo);
                    //jikaproduk kosong, tampilkan pesan
                    if (produkService.getSemuaProduk().isEmpty()) {
                        System.out.println("Belum ada produk yang ditambahkan.");
                        //pilih opsi untuk menambahkan produk baru
                        System.out.print("Apakah Anda ingin menambahkan produk baru? (y/n): ");
                        String tambahBaru = scanner.nextLine();
                        if (tambahBaru.equalsIgnoreCase("y")) {
                            //panggil case 1 untuk menambahkan produk baru
                            System.out.print("Pilih jenis produk (1. Elektronik, 2. Makanan): ");
                            int jenis = scanner.nextInt();
                            scanner.nextLine(); // membersihkan newline 
                            System.out.print("ID: ");
                            String id = scanner.nextLine();
                            System.out.print("Nama: ");
                            String nama = scanner.nextLine();
                            System.out.print("Harga: ");
                            double harga = scanner.nextDouble();
                            scanner.nextLine(); // membersihkan newline
                            if (jenis == 1) {
                                System.out.print("Merk: ");
                                String merk = scanner.nextLine();
                                System.out.print("Tipe: ");
                                String tipe = scanner.nextLine();
                                produkService.tambahProduk(new Elektronik(id, nama, harga, merk, tipe));
                            } else if (jenis == 2) {
                                System.out.print("Jenis Makanan: ");
                                String jenisMakanan = scanner.nextLine();
                                System.out.print("Tanggal Kadaluarsa (dd-mm-yyyy): ");
                                String tanggalKadaluarsa = scanner.nextLine();
                                produkService.tambahProduk(new Makanan(id, nama, harga, jenisMakanan, tanggalKadaluarsa));
                            } else {
                                System.out.println("Jenis produk tidak valid.");
                            }
                        } else {
                            System.out.println("Kembali ke menu utama.");
                        }
                }}
                case 3 -> {
                    System.out.print("Masukkan nama produk untuk pencarian: ");
                    String namaCari = scanner.nextLine();
                    produkService.cariProdukByNama(namaCari).forEach(Produk::tampilkanInfo);
                }
                case 4 -> {
                    System.out.print("Masukkan harga minimum untuk filter produk mahal: ");
                    double hargaMinimum = scanner.nextDouble();
                    produkService.tampilkanProdukMahal(hargaMinimum);
                }
                case 5 -> produkService.tampilkanNamaUnik();
                case 6 -> produkService.urutkanBerdasarkanHaga();
                case 7 -> produkService.tampilkanMapProduk();
                case 0 -> {
                    System.out.println("Terima kasih telah menggunakan aplikasi toko!");
                    jalan = false;
                }
                default -> System.out.println("Opsi tidak valid. Silakan coba lagi.");
        }
    }
    scanner.close(); 
}
}
