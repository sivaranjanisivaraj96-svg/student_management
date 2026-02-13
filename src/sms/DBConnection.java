package sms;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {
	 
	 
	 private static final String URL = "jdbc:oracle:thin:@E6HVD6YLSFGBKRAG_MEDIUM";
	    private static final String USERNAME = "ADMIN";
	    private static final String PASSWORD = "Accessdb@123";

	    public static Connection getConnection() throws SQLException {

	        // Set Wallet Location (TNS_ADMIN)
	        System.setProperty("oracle.net.tns_admin",
	                "C:/Users/saravna/Documents/Wallet_E6HVD6YLSFGBKRAG");

	        Properties props = new Properties();
	        props.put("user", USERNAME);
	        props.put("password", PASSWORD);
	        props.put("oracle.net.ssl_server_dn_match", "true");

	        return DriverManager.getConnection(URL, props);
	        
	    }
	    
	    // test connection
//	    public static void main(String[] args) {
//	        try (Connection con = DBConnection.getConnection()) {
//	            if (con != null) {
//	                System.out.println("Connected to Oracle Cloud Successfully!");
//	            }
//	        } catch (Exception e) {
//	            e.printStackTrace();
//	        }
//	    }

}
