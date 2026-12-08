package pertemuan13.dao;

import java.sql.*;
import java.util.*;
import pertemuan13.model.Produk;
import pertemuan13.util.KoneksiDB;

public class ProdukDaoImpl implements ProdukDao {
  @Override
  public void insert(Produk p) throws Exception {
    String sql = "INSERT INTO produk "
        + "(kode,nama,idjenis,kondisi,harga,stok) "
        + "VALUES (?,?,?,?,?,?)";
    try (Connection con = KoneksiDB.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)) {
      ps.setString(1, p.getKode());
      ps.setString(2, p.getNama());
      ps.setInt(3, p.getIdjenis());
      ps.setString(4, p.getKondisi());
      ps.setDouble(5, p.getHarga());
      ps.setInt(6, p.getStok());
      ps.executeUpdate();
    }
  }

  @Override
  public int update(Produk p) throws Exception {
    String sql = "UPDATE produk SET nama=?, idjenis=?, "
        + "kondisi=?, harga=?, stok=? WHERE kode=?";
    try (Connection con = KoneksiDB.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)) {
      ps.setString(1, p.getNama());
      ps.setInt(2, p.getIdjenis());
      ps.setString(3, p.getKondisi());
      ps.setDouble(4, p.getHarga());
      ps.setInt(5, p.getStok());
      ps.setString(6, p.getKode());
      return ps.executeUpdate();
    }
  }

  @Override
  public int delete(String kode) throws Exception {
    String sql = "DELETE FROM produk WHERE kode = ?";
    try (Connection con = KoneksiDB.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)) {
      ps.setString(1, kode);
      return ps.executeUpdate();
    }
  }

  @Override
  public List<Produk> findAll() throws Exception {
    List<Produk> list = new ArrayList<>();
    String sql = "SELECT * FROM produk ORDER BY id";
    try (Connection con = KoneksiDB.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery()) {
      while (rs.next()) {
        list.add(petakan(rs));
      }
    }
    return list;
  }

  private Produk petakan(ResultSet rs) throws SQLException {
    Produk p = new Produk(rs.getString("kode"),
        rs.getString("nama"), rs.getInt("idjenis"),
        rs.getString("kondisi"), rs.getDouble("harga"),
        rs.getInt("stok"));
    p.setId(rs.getInt("id"));
    return p;
  }

  @Override
  public Produk findByKode(String kode) throws Exception {
    String sql = "SELECT * FROM produk WHERE kode = ?";
    try (Connection con = KoneksiDB.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)) {
      ps.setString(1, kode);
      try (ResultSet rs = ps.executeQuery()) {
        return rs.next() ? petakan(rs) : null;
      }
    }
  }

  public List<Produk> findAllDenganJenis() throws Exception {
    List<Produk> list = new ArrayList<>();
    String sql = "SELECT p.*, j.nama AS namajenis "
        + "FROM produk p JOIN jenis j ON p.idjenis = j.id "
        + "ORDER BY p.id";
    try (Connection con = KoneksiDB.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery()) {
      while (rs.next()) {
        Produk p = petakan(rs);
        p.setNamaJenis(rs.getString("namajenis"));
        list.add(p);
      }
    }
    return list;
  }

}
