package StudentManagementService;
import StudentManagementEntity.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Service {
	private static Scanner sc=new Scanner(System.in);
	private static String url="jdbc:postgresql://localhost:5432/school";
	private static String user="postgres";
	private static String pswd="1234";
	private static Connection connection ;
	// establish connection
	static {
		try {
			Class.forName("org.postgresql.Driver");
			connection=DriverManager.getConnection(url,user,pswd);
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public int save() {
		int res=0;
		System.out.println("enetr the student id");
		int id=sc.nextInt();
		sc.nextLine();
		System.out.println("enetr the student name");
		String name= sc.nextLine();
		System.out.println("enetr the student age");
		int age =sc.nextInt();
		String sql="INSERT into student values(?,?,?)";
		
		try {
			PreparedStatement pstm=connection.prepareStatement(sql);
			pstm.setInt(1, id);
			pstm.setString(2,name);
			pstm.setInt(3, age);
			res=pstm.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return res;
		
	}
	//update
	public int update() {
		int res=0;
		System.out.println("enter the id to be updated");
		int id=sc.nextInt();
		System.out.println("enter the age  to be updated");
		int age=sc.nextInt();
		String sql="UPDATE student set age=? where id=?";
		try {
			PreparedStatement pstm=connection.prepareStatement(sql);
			pstm.setInt(1, age);
			pstm.setInt(2, id);
			res=pstm.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return res;
		
	}
	public List<student> fetchall() {
		List<student> list=new ArrayList<student>();
		String sql="SELECT * from student";
		try {
		Statement stm=connection.createStatement();
		ResultSet rs=stm.executeQuery(sql);
		while(rs.next()) {
			list.add(new student(rs.getInt(1),rs.getString(2),rs.getInt(3)));
		}}
		catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} return list;
	}
	//delete
	public int delete() {
		int res=0;
		String sql="DELETE from student where id=?";
		System.out.println(" enter the id to be deleted");
		int id=sc.nextInt();
		try {
			PreparedStatement pstm=connection.prepareStatement(sql);
			pstm.setInt(1, id);
			res=pstm.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return res;
		
	}
	//exit
	public void exit() {
		try {
			connection.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}            
	}
}
 