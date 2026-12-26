package collection_framework;
import java.util.HashSet;
public class DemoHash {

	public static void main(String[] args) {
		
HashSet<Integer> numbers = new HashSet<>();

numbers.add(10);
numbers.add(90);

numbers.add(50);

numbers.add(80);

numbers.add(40);

numbers.add(20);

numbers.add(30);

numbers.add(10);

numbers.add(20);

numbers.add(60);

System.out.println("HashSet Elements:" + numbers);

System.out.println("Total Elements:"+numbers.size());

int max = Integer.MIN_VALUE;

for (Integer i : numbers) {
	if(i > max){
		max = i;
	}
}
		
System.out.println("Greater number:" + max);
	
}



	}


