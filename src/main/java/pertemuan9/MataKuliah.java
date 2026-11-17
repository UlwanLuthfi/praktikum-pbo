package pertemuan9;

public class MataKuliah {

  private String kode, nama;
  private int sks;

  public MataKuliah() {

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

  public int getSks() {
    return sks;
  }

  public void setSks(int sks) {
    this.sks = sks;
  }

  @Override
  public String toString() {
    return "MataKuliah [kode=" + kode + ", nama=" + nama + ", sks=" + sks + "]";
  }

}
