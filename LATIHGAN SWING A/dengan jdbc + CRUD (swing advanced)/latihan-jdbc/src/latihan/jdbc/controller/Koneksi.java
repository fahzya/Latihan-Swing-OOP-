package latihan.jdbc.controller;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;

//STRING CONNECTION
public class Koneksi {
   public Connection con; //connection
   public Statement stm; //statement
   
   //method untuk konfigurasi koneksi ke db
   public void config(){
       try {
            String url = "jdbc:mysql://127.0.0.1/db_bnn";
            String user = "root";
            String pass = "";
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            //String connection
            con = DriverManager.getConnection(url, user, pass);
            //mempersiapkan variabel utk SQL statement
            stm = (Statement) con.createStatement();
            System.out.println("Koneksi berhasil");
       } catch (Exception e) {
           System.out.println("Koneksi Gagal "+ e);
       }
       
       
       
   }
}
