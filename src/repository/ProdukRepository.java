package repository;

import java.util.List;
import java.util.ArrayList;
import model.Produk;

public class ProdukRepository implements Repository {
    private List<Produk> daftarProduk = new ArrayList<>();

    public ProdukRepository() {
        this.daftarProduk = new ArrayList<>();
    }

    @Override
    public <T> void tambah(T item) {
        daftarProduk.add((Produk) item);
    }

    @Override
    public <T> List<T> ambilSemua() {
        return (List<T>) daftarProduk;
    }
}
