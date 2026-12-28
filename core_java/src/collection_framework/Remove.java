package collection_framework;
import java.util.HashSet;

public class Remove {

	public static void main(String[] args) {
		
		HashSet<Integer> numbers =  new HashSet<>();
		
		numbers.add(10);
		numbers.add(20);
		numbers.add(30);
		numbers.add(40);
		numbers.add(50);
		numbers.add(40);
		
		System.out.println("Print all number:"+numbers);
		
		System.out.println("number exists:"+numbers.contains(50));
		
numbers.remove(20);

System.out.println("After removing 20:"+numbers);
	}

}
