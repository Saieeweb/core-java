package collection_framework;
import java.util.LinkedList;

public class City {

	public static void main(String[] args) {
		
		LinkedList<String> cities = new LinkedList<>();

		
		cities.add("pune");
		cities.add("mumbai");
		cities.add("aurangbad");
		cities.add("jalna");
		cities.add("Beed");
		
		System.out.println("Original Cities:"+cities);
		
		cities.addFirst("Nashik");
		
		cities.addLast("Kolkata");
		
		cities.removeFirst();
		System.out.println("city remove:"+cities);
		
		cities.removeLast();
		System.out.println("last city remove:"+cities);
		
		System.out.println("All Cities:");
	for (String city: cities) {
		System.out.println(city);
		}
	}

}
