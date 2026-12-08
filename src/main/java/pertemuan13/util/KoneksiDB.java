package pertemuan13.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class KoneksiDB {

  public static Connection getConnection() {
    String url = "jdbc:postgresql://localhost:5432/dbtoko";
    String user = "postgres";
    String pass = "030706";

    try {
      return DriverManager.getConnection(url, user, pass);
    } catch (Exception e) {
      System.out.println("Koneksi gagal: " + e.getMessage());
      return null;
    }
  }

  public static void main(String[] args) {
    if (getConnection() != null)
      System.out.println("Koneksi berhasil");
  }

}