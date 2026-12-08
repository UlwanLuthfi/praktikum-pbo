package pertemuan13.model;

public class Jenis {
    private int id;
    private String nama;

    public Jenis() {
    }

    // Constructor without id because PostgreSQL generates it automatically (SERIAL)
    public Jenis(String nama) {
        this.nama = nama;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }
}
