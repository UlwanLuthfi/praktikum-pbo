package pertemuan10;

import java.util.Scanner;

public class ValidasiUmur {

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.println("Validasi umur");
    System.out.println("Masukan umur kalian (harus angka): ");

    String inputUser = scanner.nextLine();

    try {
      int usia = Integer.parseInt(inputUser);

      System.out.println("Usia kamu sekarang adalah: " + usia + " tahun");
      System.out.println("Usia kamu 5 tahun kedepan adalah: " + (usia + 5) + " tahun");
    } catch (NumberFormatException e) {
      System.out.println("Angka tidak valid");
      System.out.println("Error sistem: " + e.getMessage());
    } finally {
      System.out.println("Program selesai");
      scanner.close();
    }
  }

}
