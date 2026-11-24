package pertemuan10;

public class Pembagian {

  public static void main(String[] args) {

    try {
      int angka = 20;
      int hasil = angka / 10;

      System.out.println("Hasil: " + hasil);
    } catch (ArithmeticException e) {
      System.out.println("Tidak bisa membagi dengan nol!");
    }

    try {
      int[] detailNilai = new int[5];
      detailNilai[7] = 100;

      System.out.println("Isi array berhasil dimasukan!");
    } catch (ArrayIndexOutOfBoundsException e) {
      System.out.println("Memori array melewati batas!");
      System.out.println("Pesan sistem: " + e.getMessage());
    } finally {
      System.out.println("Semua blok berhasil tercetak");
    }

  }

}
