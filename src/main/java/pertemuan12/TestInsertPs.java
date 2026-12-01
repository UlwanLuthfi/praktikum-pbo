package pertemuan12;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class TestInsertPs {

  public static void main(String[] args) {
    String sql = "INSERT INTO produk "
        + "(kode, nama, idjenis, kondisi, harga, stok) "
        + "VALUES (?, ?, ?, ?, ?, ?)";

    try (Connection con = KoneksiDB.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)) {
      ps.setString(1, "mj1");
      ps.setString(2, "Meja");
      ps.setInt(3, 2);
      ps.setString(4, "baru");
      ps.setDouble(5, 750000);
      ps.setInt(6, 4);
      int n = ps.executeUpdate();
      System.out.println(n + " data tersimpan");
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

}
