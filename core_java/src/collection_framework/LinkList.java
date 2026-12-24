package collection_framework;
import java.util.LinkedList;

public class LinkList {

	public static void main(String[] args) {

		
		LinkedList<String> student = new LinkedList<>();
		
		student.add("saiee");
		student.add("nandini");

		student.add("tanu");

		student.add("siddhi");

		student.add("prachi");
//print all student
System.out.println("student Name:"+student);

			//add first elements
student.addFirst("siddhi");
//add last elements

student.addLast("tanu");
System.out.println("After adding: " + student);

// Get first and last element

System.out.println("First Student: " + student.getFirst());
System.out.println("Last Student: " + student.getLast());

// Remove first and last element
student.removeFirst();
student.removeLast();
System.out.println("After removing: " + student);

//Print using for loop
System.out.println("All Students:");

for (String name : student) {
    System.out.println(name);
}
	}
}
















