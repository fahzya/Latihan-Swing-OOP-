package latihan.jdbc.controller;

import latihan.jdbc.model.Pasien;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.table.DefaultTableModel;

public class ControllerPasien {
    public Statement stm;
    public ResultSet res;
    public String sql;
    
    //Untuk mendesain tabel dg kolom2 tertentu
    DefaultTableModel dtm = new DefaultTableModel(); //objek utk membangun tabel model
    
    //konstruktor
    public ControllerPasien(){
        Koneksi db = new Koneksi();
        db.config();
        this.stm = db.stm;
    }
    
    //method utk membuat model/desain tabel
    public DefaultTableModel buatTabel(){
        dtm.addColumn("ID");
        dtm.addColumn("NAMA PASIEN");
        dtm.addColumn("JENIS KECANDUAN");
        dtm.addColumn("PERIODE REHABILITASI");
        return dtm;
    }
    
    //method untuk mengambil data dari db -> SELECT
    public void tampilkanData(){
        try {
            //persiapan tabel dg cara clear area dtm
            dtm.getDataVector().removeAllElements();
            dtm.fireTableDataChanged();
            
            //query
            this.sql = "SELECT * FROM tb_pasien";
            
            //jalankan query
            res = stm.executeQuery(sql);
            
            //unboxing data ke dlm array / struktur data -> Object
            while(res.next()){
                Object[] obj = new Object[4]; //4 kolom
                //namanya harus sama dg di db MySQL
                obj[0] = res.getString("id");
                obj[1] = res.getString("nama");
                obj[2] = res.getString("kecanduan");
                obj[3] = res.getString("periode");
                
                //masukkan objek ke dtm
                dtm.addRow(obj);
            }
        } catch (Exception e) {
            System.out.println("Gagal Query "+ e);
        }
    }
    
    //BACKEND NAMBAH DATA
    public boolean tambahData(String a, String b, int c){
        //hubungkan dengan model
        Pasien ps = new Pasien();
        ps.setNama(a);
        ps.setKecanduan(b);
        ps.setPeriode(c);
        
        try {
            this.sql="INSERT INTO tb_pasien (nama,kecanduan,periode) VALUES('"+ps.getNama()+"','"+ps.getKecanduan()+"',"+ps.getPeriode()+")"; //VALUES: semua kolom diinput
            
            //jalankan query
            //utk INSERT, UPDATE, DELETE menggunakan
            //executeUpdate
            this.stm.executeUpdate(sql);
            return true;
        } catch (Exception e) {
            return false;
            
        }
    }
    
    //BACKEND UPDATE UBAH/UPDATE DATA
    public boolean ubahData(int a, String b, String c, int d){
        Pasien ps = new Pasien();
        ps.setId(a);
        ps.setNama(b);
        ps.setKecanduan(c);
        ps.setPeriode(d);
        
        try {
            this.sql="UPDATE tb_pasien SET "
                    + "nama='"+ps.getNama()+"',"
                    + "kecanduan='"+ps.getKecanduan()+"',"
                    + "periode="+ps.getPeriode()+""
                    + " WHERE id="+ps.getId()+"";
            this.stm.executeUpdate(sql);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    
    //BACKEND HAPUS/DELETE DATA
    public boolean hapusData(int a){
        Pasien ps = new Pasien();
        ps.setId(a);
        try {
            this.sql="DELETE FROM tb_pasien WHERE id="+ps.getId();
            this.stm.executeUpdate(sql);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
 
 
    
}
