package com.pro1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Properties;
import java.util.Scanner;

public class JdbcPro66 {
	
	String driver = "oracle.jdbc.OracleDriver";
	String Dburl = "jdbc:oracle:thin:@localhost:1521:orcl";
	String DbUname = "mydb";
	String Dbpwd = "pramod";
	
	Scanner sc = new Scanner(System.in);
	
	Connection connect() {
		System.out.println("Connection creating !!!");
		Connection con = null;
		try {
			Class.forName(driver);
			con = DriverManager.getConnection(Dburl, DbUname, Dbpwd);
			System.out.println("Data base Connetcted Succesfully!!!");
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return con;
		
	}
	
	void Operations() {
		Connection con = connect();
		try {
			PreparedStatement psmt  = con.prepareStatement("INSERT INTO PATIENT VALUES(?, ?, ?, ?)");
			PreparedStatement psmt2 = con.prepareStatement("SELECT * FROM PATIENT WHERE PID = ?");
			PreparedStatement psmt3 = con.prepareStatement("SELECT * FROM PATIENT");
			PreparedStatement psmt4 = con.prepareStatement("UPDATE PATIENT SET PCONTACT = ? WHERE PID = ?");
			PreparedStatement psmt5 = con.prepareStatement("DELETE FROM PATIENT WHERE PID = ?");
			
			while(true) {
				System.out.println("Welcome to Patient Portal !!!!");
				System.out.println("\n1. Add patient \n 2. view the patient data \n 3. Retrive the patient data \n 4. Updating patient data \n 5. Deleting tha patient data \n 6. exit site !!! ");
				System.out.println("Enter your Choice!!!!");
				
				 
				int choice = Integer.parseInt(sc.nextLine());
				switch(choice) {
				case 1: 
					System.out.println("\n Adding the patient Data!!");
					
					System.out.println("Enter patient Id !!");
					int p_id = Integer.parseInt(sc.nextLine());
					
					System.out.println("Enter patient Name !!");
					String p_name  =  sc.nextLine();
					
					System.out.println("Enter patient age  !!");
					int p_age = Integer.parseInt(sc.nextLine());
					
					System.out.println("Enter patient Contact  !!");
					long p_contact  = Long.parseLong(sc.nextLine());
					
					psmt.setInt(1, p_id);
					psmt.setString(2, p_name);
					psmt.setInt(3, p_age);
					psmt.setLong(4, p_contact);
					
					int rowCount = psmt.executeUpdate();
					if(rowCount>0) {
						System.out.println("data inserted");
					}else {
						System.err.println("Data not inserted!!");
					}
					
					
					
					
					break;
				case 2: 
					System.out.println("Viewing The Patient Data !!!");
					System.out.println("Enter Patient ID ");
					int pid = Integer.parseInt(sc.nextLine());
					psmt2.setInt(1, pid);
					
					ResultSet rs = psmt2.executeQuery();
					while(rs.next()) {
						System.out.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getString(4));
					}
					System.out.println("Data Viewed");
					
					
					
					
					break;
				case 3: 
					System.out.println("Retriving the patient data ");
//					String sql3 = "SELECT * FROM PATIENT";
					ResultSet rs3 = psmt3.executeQuery();
					while(rs3.next()) {
						System.out.println(rs3.getString(1)+" "+rs3.getString(2)+" "+rs3.getString(3)+" "+rs3.getString(4));
					}
					System.out.println("Data Retrived Succesfully!!");
					
					break;
				case 4: 
					System.out.println("Updateing tha patient data ");
//					 String sql4 = "UPDATE PATIENT SET PCONTACT = 8523698523 WHERE PID = ?";
					System.out.println("Set the patient Contact ");
					long pCon = Long.parseLong(sc.nextLine());
					
					 System.out.println("Enter a PID: ");
					 int pid4 = Integer.parseInt(sc.nextLine());
					 
					 psmt4.setLong(1, pCon);
					 psmt4.setInt(2, pid4);
					 int rowCount4 = psmt4.executeUpdate();
					 if(rowCount4>0) {
						 System.out.println("Data Updated!!");
					 }else {
						 System.out.println("Data NOT Updated!!");
					 }
					
					break;
				case 5: 
					System.out.println("deleting the patient data!!");
					
					
					System.out.println("Enter Patient PID ::");
					int pid5 = Integer.parseInt(sc.nextLine());
					psmt5.setInt(1, pid5);
					
					int rowCount5 = psmt5.executeUpdate();
					if(rowCount5>0) {
						System.out.println("Data Deleted");
					}else {
						System.out.println("Data NOT Deleted");
					}
					
					break;
				case 6: 
					System.out.println("thank you for visiting !!!!");
					System.exit(0);
				}
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	public static void main(String[] args) {
		JdbcPro66 obj = new JdbcPro66();
		obj.Operations();
	}
}

