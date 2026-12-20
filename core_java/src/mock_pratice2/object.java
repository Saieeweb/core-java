package mock_pratice2;

public class object {

	public static void main(String[] args) {
		Student1 first = new Student1();
		System.out.println(first.name);
		System.out.println(first.marks);
		first.study();
	}
}
	
class Student1{
	
	int marks = 89;
	String name = "Saiee";
	
	void study() {
		System.out.println("good student");
	}
}
	


