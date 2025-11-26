package com.model.Dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.model.Student;

public class StudentDao {
	
	//Steps to connect java with DB
	String url = "jdbc:mysql://localhost:3306/studentdb?allowPublicKeyRetrieval=true&useSSL=false"; // database
	// details
	String username = "root"; // MySQL credentials
	String password = "root";
	Connection con = null;
	
	public StudentDao() throws ClassNotFoundException, SQLException{
		
		//loading driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		//connection establishment
		con = DriverManager.getConnection(url, username, password);
		
	}

	public int insertStudentDetails(Student student) throws SQLException {
		
		//create a query
		String insertstudentDetails = "INSERT into student (firstName,email,contactNo,dob,skills,qualification,academy,lastname,gender,role) values(?,?,?,?,?,?,?,?,?,?);";

		PreparedStatement ps = con.prepareStatement(insertstudentDetails);
		ps.setString(1, student.getFirstName());
		ps.setString(2, student.getEmail());
		ps.setLong(3, student.getContactNo());
		ps.setDate(4, Date.valueOf(student.getDob()));
		ps.setString(5, student.getSkills());
		ps.setString(6, student.getQualification());
		ps.setString(7, student.getAcademy());
		ps.setString(8, student.getLastName());
		ps.setString(9, student.getGender());
		ps.setString(10, student.getRole());
		
		
		int result = ps.executeUpdate();
		/*
		 * if result is 1 it means row got inserted successfully 
		 * then retrieve the entered students rollno
		 */
		if(result == 1) {
			String getStuRegIdQuery = "SELECT rollno from student where firstName = ? and contactNo = ?;";
			ps = con.prepareStatement(getStuRegIdQuery);
			ps.setString(1, student.getFirstName());
			ps.setLong(2, student.getContactNo());
			
			ResultSet rs = ps.executeQuery();
			if(rs != null) {
				while(rs.next()) {
					student.setRollno(rs.getInt(1));
				}
			}
		}
		return student.getRollno();
		
	}
	public boolean insertStuCredentials(Student student, String password, boolean credentialInsertionSuccess)
			throws SQLException {

	

			String insertLoginCredos = "INSERT into logincredentials (Uid,password,rollno,role) values(?,?,?,?);";

			PreparedStatement ps = con.prepareStatement(insertLoginCredos);
			ps.setString(1, student.getStuUid());
			ps.setString(2, password);
			ps.setInt(3, student.getRollno());
			ps.setString(4, student.getRole());

			int result = ps.executeUpdate();

			if (result == 1) {
				credentialInsertionSuccess = true;
			}

		
		return credentialInsertionSuccess;
	}
	
	public Student fetchStudentDetail(String username) throws SQLException {
		ResultSet rs = null;
		int rollno = 0;
		Student std = new Student();
		//create a query
		String fetchStudentRollno = "SELECT rollno from logincredentials where Uid=?;";
		
		PreparedStatement stmt = con.prepareStatement(fetchStudentRollno);
		stmt.setString(1, username);
		rs = stmt.executeQuery();
		if(rs!=null) {
			while(rs.next()) {
				rollno=rs.getInt("rollno");
			}
		}
		if(rollno!=0) {
			String fetchStudentDetail = "SELECT * from student where rollno=?;";
			
			PreparedStatement stm = con.prepareStatement(fetchStudentDetail);
			stm.setInt(1, rollno);
			rs = stm.executeQuery();
			if(rs!=null) {
				while(rs.next()) {
					std.setRollno(rs.getInt("rollno"));
					std.setFirstName(rs.getString("firstName"));
					std.setLastName(rs.getString("lastname"));
					std.setGender(rs.getString("gender"));
					std.setEmail(rs.getString("email"));
					std.setContactNo(rs.getLong("contactno"));
					std.setDob(rs.getDate("dob").toLocalDate());
					std.setAcademy(rs.getString("academy"));
					std.setQualification(rs.getString("qualification"));
					std.setSkills(rs.getString("skills"));
					
				}
			}
		
		}
		return std;
	}
	public ResultSet fetchStudentDetails() throws SQLException{
		ResultSet rs = null;
		String fetchStudentDetails = "SELECT * from student;";
		
		Statement stm = con.createStatement();
		
		rs = stm.executeQuery(fetchStudentDetails);
		
		return rs;
		
	}
	public int updateStudentDetails(Student stuDetails) throws SQLException{

		String updatestudentDetails = "UPDATE student SET rollno=?,firstName=?,lastName=?,dob=?,gender =?,academy =?,email=?,contactNo=?,qualification=?,skills=? where rollno=?;";

		PreparedStatement ps = con.prepareStatement(updatestudentDetails);

		ps = con.prepareStatement(updatestudentDetails);
		ps.setInt(1, stuDetails.getRollno());
		ps.setString(2, stuDetails.getFirstName());
		ps.setString(3, stuDetails.getLastName());
		ps.setDate(4, Date.valueOf(stuDetails.getDob()));
		ps.setString(5, stuDetails.getGender());
		ps.setString(6, stuDetails.getAcademy());
		ps.setString(7, stuDetails.getEmail());
		ps.setLong(8, stuDetails.getContactNo());
		ps.setString(9, stuDetails.getQualification());
		ps.setString(10, stuDetails.getSkills());
		ps.setInt(11, stuDetails.getRollno());
		System.out.println(ps);
		int result = ps.executeUpdate();
	

		return result;
}
}
