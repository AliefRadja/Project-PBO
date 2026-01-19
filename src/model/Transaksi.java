package model;

public class Transaksi {
    private Pelanggan pelanggan;
    private PlayStation ps;
    private int jam;

    public Transaksi(Pelanggan pelanggan, PlayStation ps, int jam) {
        this.pelanggan = pelanggan;
        this.ps = ps;
        this.jam = jam;
    }

    public Pelanggan getPelanggan() { return pelanggan; }
    public PlayStation getPs() { return ps; }
    public int getJam() { return jam; }
    public int getTotal() { return jam * ps.getHarga(); }
}
