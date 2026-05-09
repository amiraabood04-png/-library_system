package config;
import dao.StudentDAO;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
public class DBConnection {
    private static DBConnection insatnce;
  //  private static final String URL ="jdbc:mysql://localhost:3306/library-system";
    private static final String URL ="jdbc:mysql://localhost:3306/library_system";
    private static final String USER ="root";
    private static final String PASSWORD = "MySql@2024";
    private Connection conn;
    
    private DBConnection(){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
        Logger.getLogger(StudentDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    public static DBConnection getInstance(){
        if(insatnce ==null)
            insatnce = new DBConnection();
        return insatnce;
        
    }
    
    public synchronized Connection getConnection() throws SQLException {
        if(conn == null ||conn.isClosed()){
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
        }
        return conn;
    }
    
    public synchronized void closeConnection() throws SQLException{
        if(conn !=null){
            if(!conn.isClosed()){
                conn.close();
            }
        }
    }
    
    
}
