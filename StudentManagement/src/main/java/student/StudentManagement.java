package student;
public class StudentManagement {
	private int studentId;
	private String name;
	private String fatherName;
	private String email;
	private String gender;
	private String contact;
	
	public int getStudentId() {
		return studentId;
	}
	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getFatherName() {
		return fatherName;
	}
	public void setFatherName(String fatherName) {
		this.fatherName = fatherName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	
	public String getContact() {
		return contact;
	}
	public void setContact(String contact) {
		this.contact = contact;
	}
	
	public StudentManagement(int studentId, String name, String fatherName, String email, String gender,
			String contact) {
		super();
		this.studentId = studentId;
		this.name = name;
		this.fatherName = fatherName;
		this.email = email;
		this.gender = gender;
		this.contact = contact;
	}
	public StudentManagement() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "StudentManagement [studentId=" + studentId + ", name=" + name + ", fatherName=" + fatherName
				+ ", email=" + email + ", gender=" + gender + ", contact=" + contact + "]";
	}
	
	
}

