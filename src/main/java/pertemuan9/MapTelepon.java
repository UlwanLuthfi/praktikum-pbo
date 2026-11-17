package pertemuan9;

import java.util.HashMap;
import java.util.Map;

public class MapTelepon {

  public static void main(String[] args) {

    Map<String, String> telp = new HashMap<>();

    telp.put("Budi", "081212345678");
    telp.put("Dewi", "081312345678");
    telp.put("Anis", "081412345678");

    System.out.println("No. telp Budi: " + telp.get("Budi"));

    System.out.println("\nDaftar Telepon Siswa STTNF");

    for (String nama : telp.keySet()) {
      String no = telp.get(nama);
      System.out.println("Siswa: " + nama + "\nNo. telp: " + no);
    }

  }

}
