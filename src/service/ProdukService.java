package service;

import java.util.*;
import java.util.stream.Collectors;
import model.Produk;
import repository.Repository;

public class ProdukService {
    private Repository produkRepository;

    public ProdukService(Repository produkRepository) {
        this.produkRepository = produkRepository;
    }

    public void tambahProduk(Produk produk) {
        produkRepository.tambah(produk);
    }

    public List<Produk> getSemuaProduk() {
        return produkRepository.ambilSemua();
    }

    public List<Produk> cariProdukByNama(String nama) {
        return getSemuaProduk().stream()
                .filter(p -> p.getNama().toLowerCase().contains(nama.toLowerCase()))
                .collect(Collectors.toList());
    }

    public void tampilkanProdukMahal (double hargaMinimum) {
        System.out.println("\n=== FILTER PRODUK MAHAL (HARGA > " + hargaMinimum + ") ===");
        List<Produk> produkMahal = getSemuaProduk().stream()
                .filter(p -> p.getHarga() > hargaMinimum)
                .collect(Collectors.toList());

        if (produkMahal.isEmpty()) {
            System.out.println("Tidak ada produk dengan harga di atas " + hargaMinimum);
        } else {
            System.out.println("Produk dengan harga di atas " + hargaMinimum + ":");
            produkMahal.forEach(Produk::tampilkanInfo);
        }
    }

    public void tampilkanNamaUnik   () {
        System.out.println("\n=== NAMA PRODUK UNIK (SET) ===");
        Set<String> namaUnik = getSemuaProduk().stream()
                .map(Produk::getNama)
                .collect(Collectors.toSet());

        System.out.println("Nama produk unik:");
        namaUnik.forEach(System.out::println);
    }

    public void urutkanBerdasarkanHaga() {
        System.out.println("\n=== PRODUK URUTAN HARGA (SORTED) ===");
        List<Produk> produkTerurut = getSemuaProduk().stream()
                .sorted(Comparator.comparingDouble(Produk::getHarga))
                .collect(Collectors.toList());

        System.out.println("Produk terurut berdasarkan harga:");
        produkTerurut.forEach(Produk::tampilkanInfo);
    }

    public void tampilkanMapProduk() {
        System.out.println("\n=== MAP PRODUK (ID -> NAMA) ===");
        Map<String, String> mapProduk = getSemuaProduk().stream()
                .collect(Collectors.toMap(Produk::getId, Produk::getNama));

        System.out.println("Map produk (ID -> Nama):");
        mapProduk.forEach((id, nama) -> System.out.println("ID: " + id + " -> Nama: " + nama));
    }
}