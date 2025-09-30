package lab_1.PS_2;

import java.sql.*;
import java.util.*;

public class DeleteProduct {
	
	public static void main(String[] args) {
		
		try {
			
			Scanner sc=new Scanner(System.in);
			
			//Step 1: Load the Driver
			Class.forName("oracle.jdbc.driver.OracleDriver");
			
			Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","rohit","rohit");
			
			String sql="DELETE from products where product_code = ?";
			System.out.print("Enter Product Code : ");
			int pCode=sc.nextInt();
			
			PreparedStatement ps=con.prepareStatement(sql);
			
			ps.setInt(1, pCode);
			int n=ps.executeUpdate();
			
			if(n>0) {
				System.out.println("Record Deleted Successfully..");
			}
			con.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
