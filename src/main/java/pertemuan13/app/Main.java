package pertemuan13.app;

import java.util.List;
import pertemuan13.dao.JenisDao;
import pertemuan13.dao.JenisDaoImpl;
import pertemuan13.dao.ProdukDao;
import pertemuan13.dao.ProdukDaoImpl;
import pertemuan13.model.Jenis;
import pertemuan13.model.Produk;

public class Main {
  public static void main(String[] args) {
    try {
      JenisDao jenisDao = new JenisDaoImpl();
      ProdukDao produkDao = new ProdukDaoImpl();

      // 1. Test JenisDao: insert & findAll
      System.out.println("=== TEST JENIS DAO ===");
      // jenisDao.insert(new Jenis("Elektronik"));
      List<Jenis> daftarJenis = jenisDao.findAll();
      for (Jenis j : daftarJenis) {
        System.out.println(j.getId() + " | " + j.getNama());
      }

      // Use an existing id from jenis table for foreign key consistency
      int validIdJenis = daftarJenis.get(0).getId();

      // 2. Test ProdukDao: insert
      System.out.println("\n=== TEST PRODUK DAO: INSERT ===");
      Produk produkBaru = new Produk("kp1", "Kipas Angin", validIdJenis, "baru", 750000, 4);
      produkDao.insert(produkBaru);
      System.out.println("Inserted product with code: " + produkBaru.getKode());

      // 3. Test ProdukDao: findAll
      System.out.println("\n=== TEST PRODUK DAO: FIND ALL ===");
      for (Produk p : produkDao.findAll()) {
        System.out.println(p.getKode() + " | " + p.getNama() + " | " + p.getHarga());
      }

      // 4. Test ProdukDao: findAllDenganJenis (JOIN)
      System.out.println("\n=== TEST PRODUK DAO: FIND ALL DENGAN JENIS ===");
      for (Produk p : produkDao.findAllDenganJenis()) {
        System.out.println(p.getKode() + " | " + p.getNama() + " | Jenis: " + p.getNamaJenis());
      }

      // 5. Test ProdukDao: findByKode (with null check)
      System.out.println("\n=== TEST PRODUK DAO: FIND BY KODE ===");
      Produk dicari = produkDao.findByKode("kp1");
      if (dicari != null) {
        System.out.println("Found: " + dicari.getNama() + " (Stock: " + dicari.getStok() + ")");
      } else {
        System.out.println("Product not found.");
      }

      // 6. Test ProdukDao: update
      System.out.println("\n=== TEST PRODUK DAO: UPDATE ===");
      if (dicari != null) {
        dicari.setNama("Kipas Angin Berdiri");
        dicari.setHarga(820000);
        dicari.setStok(10);
        int updatedRows = produkDao.update(dicari);
        System.out.println("Updated rows: " + updatedRows);
      }

      // 7. Test ProdukDao: delete
      System.out.println("\n=== TEST PRODUK DAO: DELETE ===");
      int deletedRows = produkDao.delete("kp1");
      System.out.println("Deleted rows: " + deletedRows);

    } catch (Exception e) {
      System.err.println("Database operation failed: " + e.getMessage());
      e.printStackTrace();
    }
  }
}