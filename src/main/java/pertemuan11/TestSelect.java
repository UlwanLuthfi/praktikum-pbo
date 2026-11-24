package pertemuan11;

import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Connection;

public class TestSelect {
  public static void main(String[] args) {
    try (Connection con = KoneksiDB.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(
            "SELECT kode, nama, harga FROM produk")) {
      while (rs.next()) {
        String kode = rs.getString("kode");
        String nama = rs.getString("nama");
        double harga = rs.getDouble("harga");
        System.out.println(kode + " | " + nama + " | " + harga);
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}
