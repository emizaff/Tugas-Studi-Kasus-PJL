package model;

import util.FormatUtil;

public class Elektronik extends Produk {
    private String merk;
    private String tipe;

    public Elektronik(String id, String nama, double harga, String merk, String tipe) {
        super(id, nama, harga);
        this.merk = merk;
        this.tipe = tipe;
    }
    public String getMerk() {
        return merk;
    }
    public String getTipe() {
        return tipe;
    }
    @Override
    public void tampilkanInfo() {
        System.out.println("ID: " + getId());
        System.out.println("Nama: " + getNama());
        System.out.println("Harga: " + FormatUtil.formatRupiah(getHarga()));
        System.out.println("Merk: " + merk);
        System.out.println("Tipe: " + tipe);
    }
}
