package pertemuan11;

import java.sql.Connection;
import java.sql.Statement;

public class TestInsert {
  public static void main(String[] args) {
    try (Connection con = KoneksiDB.getConnection();
        Statement st = con.createStatement()) {
      st.executeUpdate("INSERT INTO produk " +
          "(kode,nama,idjenis,kondisi,harga,stok) " +
          "VALUES ('lp1','Laptop',1,'baru',8000000,2)");
      System.out.println("Data tersimpan");
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}
