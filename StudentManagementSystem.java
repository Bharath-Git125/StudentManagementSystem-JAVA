import java.util.*;
public class StudentManagementSystem {

	public static void main(String[] args) {
		ArrayList<Student> al = new ArrayList<Student>();
		Scanner sc = new Scanner(System.in);
		System.err.println("****WELCOME****");
		while(true) {
			System.out.println("\n*****==STUDENT MANAGEMENT SYSTEM==*****");
			System.out.println("1)Add Student");
			System.out.println("2)View All Student");
			System.out.println("3)Search Student by RollNo");
			System.out.println("4)Update Student");
			System.out.println("5)Delete Student");
			System.out.println("6)EXIT");
			System.out.println("PLEASE ENTER YOUR CHOICE");
			int choice =sc.nextInt();
			switch (choice) {
			case 1:
				System.out.println("please enter your rollNo: ");
				int rollno = sc.nextInt();
				System.out.println("please enter your name:");
				String name = sc.next();
				System.out.println("please enter your marks:");
				int marks = sc.nextInt();
				Student newSt = new Student(rollno,name,marks);
				al.add(newSt);
				System.out.println("STUDENT ADDED SUCCESFULLY! ");
				break;
			case 2:
				if(al.isEmpty())
					System.out.println("Student not found!!");
				else
					System.out.println("Students found!");
				for(Student s:al) {
					s.display();
				}
				break;
			case 3:
				System.out.println("Enter RollNo for Search:");
				int search = sc.nextInt();
				boolean found = false;

				for (Student s : al) {
					if (s.StudentRollNo == search) {
						System.out.println("Student found!");
						s.display();
						found = true;
						break;
					}
				}

				if (!found)
					System.out.println("Student not found! please enter correct RollNo(or)Add student details");
				break;

			case 4:
				System.out.println("Enter RollNo for Updates!:");
				int up = sc.nextInt();
				found = false;
				for (Student s : al) {
					if(s.StudentRollNo==up)
						sc.nextLine();
					System.out.println("Enter new  name:");
					s.StudentName = sc.nextLine();
					System.out.println("Enter new marks:");
					s.StudentMarks=sc.nextInt();
					System.out.println("STUDENT UPDATED SUCCESFULLY.");
					found=true;
					break;

				}
				if(!found)
					System.out.println("student not found!");
				break;
			case 5:
				System.out.println("Enter roll no to delete:");
				int dl= sc.nextInt();
				boolean remove=al.removeIf(s->s.StudentRollNo==dl);
				if(remove)
					System.out.println("Student removed(Deleted)SuccesFully!");
				else
					System.out.println("student not found!");
				break;
			case 6:
				System.out.println("EXITING THE PROGRAM!(THANK YOU)");
				System.exit(0);
			default:
				System.err.println("some error occur please enter any from number 1 to 6");
				sc.close();
			}
		}
	}
}

