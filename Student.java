
public class Student {
	int StudentRollNo;
	String StudentName;
	int StudentMarks;
	
	Student(int StudentRollNo,String StudentName,int StudentMarks){
		this.StudentRollNo=StudentRollNo;
		this.StudentName=StudentName;
		this.StudentMarks=StudentMarks;
	}
	void display() {
		System.out.println("Student rollNo is: "+StudentRollNo+"Student Name is: "+StudentName+"Student Marks He got is: "+StudentMarks);
	}
}
