package mock_pratice2;

public class obje2 {

	public static void main(String[] args) {
City first = new City();
System.out.println(first.name);
System.out.println(first.population);
System.out.println(first.school);
System.out.println(first.train);
first.display();
	}

}
class City{
	
	int school = 10;
	String name = "pune";
	double population = 140.000;
	short train = 150;
	
	void display() {
		System.out.println("city of dream");
	}
	
}
