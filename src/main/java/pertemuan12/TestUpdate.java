package pertemuan12;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class TestUpdate {

  public static void main(String[] args) {
    String sql = "UPDATE produk "
        + "SET harga = ?, stok = ? WHERE kode = ?";

    try (Connection con = KoneksiDB.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)) {
      ps.setDouble(1, 7500000);
      ps.setInt(2, 5);
      ps.setString(3, "lp1");
      int n = ps.executeUpdate();
      System.out.println(n > 0 ? "Data diubah"
          : "Kode tidak ditemukan");
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

}
