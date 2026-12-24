package collection_framework;
import java.util.ArrayList;

public class EvenNum {

	public static void main(String[] args) {
		
		ArrayList<Integer> Numbers = new ArrayList<>();
		
		Numbers.add(12);
		Numbers.add(45);
		Numbers.add(67);
		Numbers.add(68);
		Numbers.add(89);
		Numbers.add(90);
		Numbers.add(23);
		Numbers.add(456);
		Numbers.add(467);
		Numbers.add(890);
		
		System.out.println("Even number:");
		
		for (int i = 0; i<Numbers.size(); i++) {
			if(Numbers.get(i)%2==0) {
				System.out.println(Numbers.get(i));
			}
			
		}
System.out.println("odd numbers:");

for (int i=0; i<Numbers.size(); i++) {
	if (Numbers.get(i)%2!=0) {
		System.out.println(Numbers.get(i));
	}
}

int sum = 0;
for (int i=0; i<Numbers.size(); i++) {
	sum = sum + Numbers.get(i);
}

System.out.println("Sum of all numbers: " + sum);


	}

}
