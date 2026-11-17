package pertemuan9;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Kantin {

  public static void main(String[] args) {

    List<Menu> daftarMenu = new ArrayList<>();

    Menu m1 = new Menu();
    Menu m2 = new Menu();
    Menu m3 = new Menu();
    Menu m4 = new Menu();
    Menu m5 = new Menu();
    Menu m6 = new Menu();

    m1.setKode("M01");
    m1.setNamaMenu("Nasi Goreng");
    m1.setHarga(15000);
    m1.setSisaStok(8);

    m2.setKode("M02");
    m2.setNamaMenu("Mie Ayam");
    m2.setHarga(13000);
    m2.setSisaStok(12);

    m3.setKode("M03");
    m3.setNamaMenu("Es Teh");
    m3.setHarga(5000);
    m3.setSisaStok(12);

    m4.setKode("M04");
    m4.setNamaMenu("Bakso");
    m4.setHarga(10000);
    m4.setSisaStok(10);

    m5.setKode("M05");
    m5.setNamaMenu("Ketoprak");
    m5.setHarga(12000);
    m5.setSisaStok(12);

    m6.setKode("M06");
    m6.setNamaMenu("Bubur");
    m6.setHarga(7000);
    m6.setSisaStok(7);

    daftarMenu.add(m1);
    daftarMenu.add(m2);
    daftarMenu.add(m3);
    daftarMenu.add(m4);
    daftarMenu.add(m5);
    daftarMenu.add(m6);

    System.out.println("=== Daftar Menu ===");

    for (Menu m : daftarMenu) {
      System.out.println(m);
    }
    System.out.println("Jumlah menu : " + daftarMenu.size());

    Map<String, Integer> sisaStok = new HashMap<>();

    sisaStok.put("Nasi Goreng", 12);
    sisaStok.put("Mie Ayam", 8);
    sisaStok.put("Es Teh", 30);
    sisaStok.put("Bakso", 10);
    sisaStok.put("Ketoprak", 12);
    sisaStok.put("Bubur", 7);

    System.out.println("\n=== Stok ===");
    System.out.println("Stok Mie Ayam : " + sisaStok.get("Mie Ayam"));

    for (String nama : sisaStok.keySet()) {

      System.out.println(nama + " tersisa " + sisaStok.get(nama));
    }

    System.out.println("\n=== Menu beserta stoknya ===");

    int totalHargaMenu = 0;

    for (Menu m : daftarMenu) {

      System.out.println(m.getNamaMenu() + " - Rp. " + m.getHarga()
          + " - sisa " + sisaStok.get(m.getNamaMenu()));

      totalHargaMenu += m.getHarga();
    }

    System.out.println("\nTotal Harga Menu: Rp. " + totalHargaMenu);

  }

}
