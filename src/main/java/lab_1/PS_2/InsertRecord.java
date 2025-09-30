package lab_1.PS_2;
import java.sql.*;

public class InsertRecord {

	public static void main(String[] args) {
		
		try {
			//Step 1: Load the Driver
			Class.forName("oracle.jdbc.driver.OracleDriver");
			
			//Step 2:Create connection
			Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","rohit","rohit");
			
			//Step 3:Handle the Exceptions
			//Step 4:Create SQL Query
			String sql="insert into products values(106,'iPhone','35000')";
			
			//Step 5:Associate SQL Query with connection.
			Statement stmt=con.createStatement();
			int i=stmt.executeUpdate(sql);
			
			if(i>0) {
				System.out.println("Record Inserted Successfully...");
			}
			
			//step 8:Close the Connection
			
			con.close();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
	}
}
