package pertemuan12;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class TestDelete {

  public static void main(String[] args) {
    String sql = "DELETE FROM produk WHERE kode = ?";
    try (Connection con = KoneksiDB.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)) {
      ps.setString(1, "mj1");
      int n = ps.executeUpdate();
      System.out.println(n > 0 ? "Data dihapus"
          : "Kode tidak ditemukan");
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

}
