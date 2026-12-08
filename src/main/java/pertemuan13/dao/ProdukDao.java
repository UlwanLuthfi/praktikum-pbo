package pertemuan13.dao;

import java.util.List;
import pertemuan13.model.Produk;

public interface ProdukDao {
  void insert(Produk p) throws Exception;

  int update(Produk p) throws Exception;

  int delete(String kode) throws Exception;

  List<Produk> findAll() throws Exception;

  List<Produk> findAllDenganJenis() throws Exception;

  Produk findByKode(String kode) throws Exception;
}