package pertemuan12;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TestSelectPs {

  public static void main(String[] args) {
    String sql = "SELECT kode, nama, harga " + "FROM produk WHERE kondisi = ?";

    try (Connection con = KoneksiDB.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)) {
      ps.setString(1, "baru");
      try (ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
          System.out.println(rs.getString("kode")
              + " | " + rs.getString("nama")
              + " | " + rs.getDouble("harga"));
        }
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

}
