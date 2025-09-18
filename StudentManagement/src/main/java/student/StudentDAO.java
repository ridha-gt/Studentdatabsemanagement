package student;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO{
	    private String jdbcURL = "jdbc:mysql://localhost:3306/studentmanagement";
	    private String jdbcUsername = "root";
	    private String jdbcPassword = "2601";

	    private Connection getConnection() throws SQLException {
	    	try {
	    	    Class.forName("com.mysql.cj.jdbc.Driver"); // For MySQL 8.x
	    	} catch (ClassNotFoundException s) {
	    	    s.printStackTrace();
	    	}

	        return DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
	    }

	    public List<StudentManagement> getAllStudentManagement() throws SQLException {
	        List<StudentManagement> list = new ArrayList<>();
	        String sql = "SELECT * FROM studentmanagement";
	        try (Connection conn = getConnection();
	             Statement stmt = conn.createStatement();
	             ResultSet rs = stmt.executeQuery(sql)) {
	            while (rs.next()) {
	            	
	            	StudentManagement stu=new StudentManagement(rs.getInt("studentid"),
	                        rs.getString("name"),
	                        rs.getString("fathername"),
	                        rs.getString("email"),
	                        rs.getString("gender"),
	                        rs.getString("contact") );
	            	
	                list.add(stu);
	                    
	            }
	        }
	        return list;
	    }

	    public void insertstudentManagement(StudentManagement stu) throws SQLException {
	        String sql = "INSERT INTO studentmanagement (studentid,name,fathername,email, gender,contact) VALUES (?, ?, ?,?,?,?)";
	        try (Connection conn = getConnection();
	             PreparedStatement stmt = conn.prepareStatement(sql)) {
	        		stmt.setInt(1, stu.getStudentId());
	            stmt.setString(2, stu.getName());  
	            stmt.setString(3, stu.getFatherName());
	            stmt.setString(4, stu.getEmail());
	            stmt.setString(5, stu.getGender());
	            stmt.setString(6, stu.getContact());
	            stmt.executeUpdate();
	        }
	    }

	    public StudentManagement getStudentManagement(int studentid) throws SQLException {
	        String sql = "SELECT * FROM studentmanagement WHERE studentid = ?";
	        try (Connection conn = getConnection();
	             PreparedStatement stmt = conn.prepareStatement(sql)) {
	            stmt.setInt(1, studentid);
	            ResultSet rs = stmt.executeQuery();
	          if(rs.next()) {
	            	StudentManagement st= new StudentManagement(rs.getInt("studentid"), rs.getString("name"), rs.getString("fathername"), rs.getString("email"),rs.getString("gender"),rs.getString("contact"));
	           System.out.println(st);
	            	return st;
	          }
	            }
			return null;
	    
	    }

	    public void updateStudentManagement(StudentManagement stu,int Studentid) throws SQLException {
	        String sql = "UPDATE studentManagement SET name=?, fathername=?, email=?, gender=?,contact=? WHERE studentid=?";
	        try (Connection conn = getConnection();
	             PreparedStatement stmt = conn.prepareStatement(sql)) {
	            stmt.setString(1, stu.getName());  
	            stmt.setString(2, stu.getFatherName());
	            stmt.setString(3, stu.getEmail());
	            stmt.setString(4, stu.getGender());
	            stmt.setString(5, stu.getContact());
	            stmt.setInt(6, stu.getStudentId());
	            stmt.executeUpdate();
	        }
	    }

	    public void deleteStudentManagement(int Studentid) throws SQLException {
	        String sql = "DELETE FROM studentmanagement WHERE studentid=?";
	        try (Connection conn = getConnection();
	             PreparedStatement stmt = conn.prepareStatement(sql)) {
	            stmt.setInt(1, Studentid);
	            stmt.executeUpdate();
	            System.out.println("close delete");
	        }
	    }
	}
	    
