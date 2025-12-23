package latihan.jdbc.model;

public class Pasien {
    private int id;
    private String nama;
    private String kecanduan;
    private int periode;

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

    public String getKecanduan() {
        return kecanduan;
    }

    public void setKecanduan(String kecanduan) {
        this.kecanduan = kecanduan;
    }

    public int getPeriode() {
        return periode;
    }

    public void setPeriode(int periode) {
        this.periode = periode;
    }
    
    
}
