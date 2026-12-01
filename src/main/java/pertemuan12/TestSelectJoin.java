package pertemuan12;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TestSelectJoin {

  public static void main(String[] args) {
    String sql = "SELECT p.kode, p.nama, j.nama AS jenis, "
        + "p.kondisi, p.harga, p.stok "
        + "FROM produk p JOIN jenis j ON p.idjenis = j.id "
        + "ORDER BY p.id";

    try (Connection con = KoneksiDB.getConnection();
        PreparedStatement pst = con.prepareStatement(sql);
        ResultSet rs = pst.executeQuery()) {
      while (rs.next()) {
        String kode = rs.getString("kode");
        String nama = rs.getString("nama");
        String jenis = rs.getString("jenis");
        String kondisi = rs.getString("kondisi");
        double harga = rs.getDouble("harga");
        int stok = rs.getInt("stok");
        System.out.println(kode + " | " + nama + " | " + jenis
            + " | " + kondisi + " | " + harga + " | " +
            stok);
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

}
