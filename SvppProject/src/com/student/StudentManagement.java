package com.student;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;
public class StudentManagement {
	private static final int Marks = 0;

	public static void main(String[] agrs) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Student Name: ");
		String name = sc.nextLine();
		
		System.out.print("Enter roll_number: ");
		String roll_number = sc.nextLine();
		sc.nextLine();
		
		
		
		System.out.print("Enter Marks: ");
		String course = sc.nextLine();
		
		String sql = "INSERT INTO students "
				+"(name, roll_number, Marks) "
				+"VALUEs(?, ?, ?)";
		
		try (Connection con = DBConnection.getConnection();
				PreparedStatement  ps = con.prepareStatement(sql)) {
			
			ps.setString(1, name);
			ps.setString(2, roll_number);
			ps.setInt(3, Marks);
			int result = ps.executeUpdate();
			
			if (result > 0) {
				System.out.println("Student Inserted Successfully!");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		sc.close();
		
	}
}


