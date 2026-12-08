package pertemuan13.dao;

import java.util.List;
import pertemuan13.model.Jenis;

public interface JenisDao {
    void insert(Jenis j) throws Exception;
    List<Jenis> findAll() throws Exception;
}
