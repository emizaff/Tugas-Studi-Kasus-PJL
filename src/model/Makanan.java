package model;

import util.FormatUtil; 

public class Makanan extends Produk {
    private String jenis;
    private String tanggalKadaluarsa;

    public Makanan(String id, String nama, double harga, String jenis, String tanggalKadaluarsa) {
        super(id, nama, harga);
        this.jenis = jenis;
        this.tanggalKadaluarsa = tanggalKadaluarsa;
    }
    public String getJenis() {
        return jenis;
    }
    public String getTanggalKadaluarsa() {
        return tanggalKadaluarsa;
    }
    @Override
    public void tampilkanInfo() {
        System.out.println("ID: " + getId());
        System.out.println("Nama: " + getNama());
        System.out.println("Harga: " + FormatUtil.formatRupiah(getHarga()));
        System.out.println("Jenis: " + jenis);
        System.out.println("Tanggal Kadaluarsa: " + tanggalKadaluarsa);
    }
}
