package collection_framework;
import java.util.HashSet;

public class Unique_Char {

	public static void main(String[] args) {
		String str = "Programming";

		//Create HashSet
		HashSet<Character> Unique = new HashSet<>();
		
		//Store each char in hashset
		for(int i =0; i< str.length(); i++) {
			Unique.add(str.charAt(i));
		}
		
		//print unique char
		System.out.println("unique char:"+ Unique);
		
		//find total unique char
		System.out.println("total unique char:"+Unique.size());
		
		
	}

}
