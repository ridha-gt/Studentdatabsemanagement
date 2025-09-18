package student;
import jakarta.servlet.RequestDispatcher;	
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/Studnetservlet")
public class Studnetservlet extends HttpServlet {
	private StudentDAO dao;

	public void init(){
		dao = new StudentDAO();
	}
	
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {
	    doGet(request, response);
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response) 
    throws ServletException, IOException {
			String action = request.getParameter("action");

try {
	if ("NEW".equals(action)) {
	    showNewForm(request, response);
	} else if ("INSERT".equals(action)) {
	    insertStudentManagement(request, response);
	} else if ("EDIT".equals(action)) {
	    showEditForm(request, response);
	} else if ("UPDATE".equals(action)) {
	    updateStudentManagement(request, response);
	} else if ("DELETE".equals(action)) {
	    deleteStudentManagement(request, response);
	} else {
	    listStudents(request, response);
	}
} 
catch (Exception s) {
    throw new ServletException(s);
}
}

private void listStudents(HttpServletRequest request, HttpServletResponse response)
    throws SQLException, IOException, ServletException {
List<StudentManagement> list = dao.getAllStudentManagement();
request.setAttribute("studentlist", list);
RequestDispatcher dispatcher = request.getRequestDispatcher("studentlist.jsp");
dispatcher.forward(request, response);
}

private void showNewForm(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
RequestDispatcher dispatcher = request.getRequestDispatcher("create-student.jsp");
dispatcher.forward(request, response);
}

private void insertStudentManagement(HttpServletRequest request, HttpServletResponse response)
    throws SQLException, IOException {
	int id = Integer.parseInt(request.getParameter("Studentid"));
String name = request.getParameter("name");
String fathername = request.getParameter("fathername");
String email = request.getParameter("email");
String gender = request.getParameter("gender");
String contact = request.getParameter("contact");

StudentManagement stu = new StudentManagement(id,name, fathername, email, gender, contact);
dao.insertstudentManagement(stu);
response.sendRedirect("Studnetservlet"); 
}

private void showEditForm(HttpServletRequest request, HttpServletResponse response)
    throws SQLException, ServletException, IOException {
int id = Integer.parseInt(request.getParameter("studentid"));
StudentManagement existing = dao.getStudentManagement(id);
System.out.println("fathima");
request.setAttribute("StudentManagement", existing);
System.out.println("set");
RequestDispatcher dispatcher = request.getRequestDispatcher("editstudent.jsp");
dispatcher.forward(request, response);
}

private void updateStudentManagement(HttpServletRequest request, HttpServletResponse response)
    throws SQLException, IOException {
	System.out.println("update");
int id = Integer.parseInt(request.getParameter("studentid"));

String name = request.getParameter("name");
String fathername = request.getParameter("fathername");
String email = request.getParameter("email");
String gender = request.getParameter("gender");
String contact = request.getParameter("contact");

StudentManagement stu = new StudentManagement(id, name, fathername, email, gender, contact);
dao.updateStudentManagement(stu, id);
response.sendRedirect("Studnetservlet");
}

private void deleteStudentManagement(HttpServletRequest request, HttpServletResponse response)
    throws SQLException, IOException {
int id = Integer.parseInt(request.getParameter("id"));
dao.deleteStudentManagement(id);
response.sendRedirect("Studnetservlet");
}
}