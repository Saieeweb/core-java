package mock_pratice2;

public class return3 {

	public static void main(String[] args) {

		
		Movie M1 = new Movie();
		int ticket = M1.getTicket();
		String name = M1.getName();
		short seat = M1.getSeat();
		System.out.println(ticket);
		System.out.println(name);
		System.out.println(seat);
		M1.display();
	}

}
class Movie{
	int getTicket() {
		return 500;
	}
	String getName() {
		return "KGF";
		
	}
	short getSeat() {
		return 200;
	}
	void display() {
		System.out.println("welcome to the hall");
	}
	
}
