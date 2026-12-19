package mock_pratice2;

public class class1 {

	public static void main(String[] args) {
Student stud = new Student();
stud.run();
	}

}
class Student{
	int id=101;
	String name="saiee";
	void run() {
	System.out.println(id);
	System.out.println(name);
}
}