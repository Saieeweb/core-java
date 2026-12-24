package collection_framework;
import java.util.ArrayList;

public class Name {

	public static void main(String[] args) {
		
		ArrayList<String> Student = new ArrayList<>();
		
		Student.add("Saiee");
		Student.add("om");
		Student.add("yash");
		Student.add("tanu");
		Student.add("rana");
		Student.add("maharana");
		Student.add("rajveer");
		Student.add("rajnandini");
		Student.add("pallavi");
		
		//print all student
		System.out.println("All Students:"+Student);
		
		//print name at index 3
		System.out.println(Student.get(3));
		
		//remove one student name
        Student.remove(6);
        System.out.println("remove name:"+Student);
        
        //check name exists
        Student.add("maharana");
        
        if(Student.contains("siddhi")) {
        	System.out.println("Student exists");
        }else {
        	System.out.println("student does not exist");
        }


	}

}
