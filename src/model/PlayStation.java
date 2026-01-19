package model;

public class PlayStation {
    private String kode;
    private String tipe;
    private int harga;

    public PlayStation(String kode, String tipe, int harga) {
        this.kode = kode;
        this.tipe = tipe;
        this.harga = harga;
    }

    public String getKode() { return kode; }
    public String getTipe() { return tipe; }
    public int getHarga() { return harga; }
}
