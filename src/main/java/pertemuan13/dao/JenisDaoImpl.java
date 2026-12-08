package pertemuan13.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import pertemuan13.model.Jenis;
import pertemuan13.util.KoneksiDB;

public class JenisDaoImpl implements JenisDao {

    @Override
    public void insert(Jenis j) throws Exception {
        String sql = "INSERT INTO jenis (nama) VALUES (?)";
        try (Connection con = KoneksiDB.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, j.getNama());
            ps.executeUpdate();
        }
    }

    @Override
    public List<Jenis> findAll() throws Exception {
        List<Jenis> list = new ArrayList<>();
        String sql = "SELECT * FROM jenis ORDER BY id";
        try (Connection con = KoneksiDB.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    private Jenis mapRow(ResultSet rs) throws SQLException {
        Jenis j = new Jenis(rs.getString("nama"));
        j.setId(rs.getInt("id"));
        return j;
    }
}
