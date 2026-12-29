package com.student;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
public class DisplayStudents {
	public static void main(String[] args) {
		String sql = "SELECT * FROM studentdetails";
		
		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			
			while (rs.next()) {
		
				System.out.println("Name: " +
						rs.getString("name"));
				
				System.out.println("roll_number: " +
						rs.getString("roll_number"));
				
				System.out.println("Marks: " +
					rs.getInt("Marks"));
				
				
				System.out.println("----------------------------");
				
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
