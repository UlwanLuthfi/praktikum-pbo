package pertemuan9;

public class Menu {

  private String kode, namaMenu;
  private int harga, sisaStok;

  public Menu() {

  }

  public String getKode() {
    return kode;
  }

  public void setKode(String kode) {
    this.kode = kode;
  }

  public String getNamaMenu() {
    return namaMenu;
  }

  public void setNamaMenu(String namaMenu) {
    this.namaMenu = namaMenu;
  }

  public int getHarga() {
    return harga;
  }

  public void setHarga(int harga) {
    this.harga = harga;
  }

  public int getSisaStok() {
    return sisaStok;
  }

  public void setSisaStok(int sisaStok) {
    this.sisaStok = sisaStok;
  }

  @Override
  public String toString() {
    return "Menu [kode=" + kode + ", namaMenu=" + namaMenu + ", harga=" + harga + ", sisaStok=" + sisaStok + "]";
  }

}
