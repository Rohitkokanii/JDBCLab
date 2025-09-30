package lab_1.PS_1;

import java.sql.*;

public class DisplayPdInfo {

	public static void main(String[] args) {
		
		try {
			//Step 1: Load the Driver
			Class.forName("oracle.jdbc.driver.OracleDriver");
			
			//Step 2:Create Connection 
			Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","rohit","rohit");
			
			//Step 3:Handle the Exceptions
			//Step 4:Create SQL Query
			String sql="select * from products";
			
			//Step 5:Associate Sql Query with connection
			Statement stmt=con.createStatement();
			
			//Step 6:Get the Result
			ResultSet rs=stmt.executeQuery(sql);
			
			//Step 7:Process the Result
			while(rs.next()) {
				
				System.out.println(" "+rs.getInt(1)+" "+rs.getString(2)+" "+rs.getInt(3));
			}
			
			//Step 8:Close the Connection
			
			con.close();
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
