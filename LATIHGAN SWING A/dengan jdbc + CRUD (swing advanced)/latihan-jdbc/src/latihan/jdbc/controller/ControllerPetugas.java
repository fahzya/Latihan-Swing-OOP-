package latihan.jdbc.controller;
import java.sql.ResultSet;
import java.sql.Statement;
import latihan.jdbc.model.Petugas;


public class ControllerPetugas {
    public Statement stm;
    public ResultSet res;
    public String sql;
    
    //Konstruktor => berisi koneksi config => ketika objek dibuat maka lgsung berjalan
    public ControllerPetugas(){
        Koneksi db = new Koneksi();
        db.config();
        this.stm = db.stm;
    }
    
    public boolean cekLogin(String a, String b){
        Petugas pt = new Petugas();
        pt.setNama(a);
        pt.setPassword(b);
        boolean status= false;
        
        try {
            //Query
            this.sql = "SELECT * FROM tb_petugas WHERE nama='"+pt.getNama()+"' AND password='"+pt.getPassword()+"'";
            
           //menjalankan query
           //khusus query SELECT menggunakan 'executeQuery'
           res = stm.executeQuery(sql); 
           
           if(res.next()) status = true; //cek nama di db
           else status = false;
           
        } catch (Exception e) {
            System.out.println("Gagal query "+ e);
        }
        return status;     
    }
    
    
}
