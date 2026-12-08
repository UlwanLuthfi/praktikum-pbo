package pertemuan13.model;

public class Produk {
  private int id;
  private String kode;
  private String nama;
  private int idjenis;
  private String kondisi;
  private double harga;
  private int stok;
  private String namaJenis; // hasil JOIN

  public Produk() {
  }

  public Produk(String kode, String nama, int idjenis,
      String kondisi, double harga, int stok) {
    this.kode = kode;
    this.nama = nama;
    this.idjenis = idjenis;
    this.kondisi = kondisi;
    this.harga = harga;
    this.stok = stok;
  }

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public String getKode() {
    return kode;
  }

  public void setKode(String kode) {
    this.kode = kode;
  }

  public String getNama() {
    return nama;
  }

  public void setNama(String nama) {
    this.nama = nama;
  }

  public int getIdjenis() {
    return idjenis;
  }

  public void setIdjenis(int idjenis) {
    this.idjenis = idjenis;
  }

  public String getKondisi() {
    return kondisi;
  }

  public void setKondisi(String kondisi) {
    this.kondisi = kondisi;
  }

  public double getHarga() {
    return harga;
  }

  public void setHarga(double harga) {
    this.harga = harga;
  }

  public int getStok() {
    return stok;
  }

  public void setStok(int stok) {
    this.stok = stok;
  }

  public String getNamaJenis() {
    return namaJenis;
  }

  public void setNamaJenis(String namaJenis) {
    this.namaJenis = namaJenis;
  }

}