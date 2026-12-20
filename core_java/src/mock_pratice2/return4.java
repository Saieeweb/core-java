package mock_pratice2;

public class return4 {

	public static void main(String[] args) {
Song S1 = new Song();
int fees = S1.getFees();
String singer = S1.getSinger();
short listner = S1.getListner();
System.out.println(fees);
System.out.println(singer);
System.out.println(listner);
S1.dislpay();

	}

}

class Song{
	
	int getFees() {
		return 10000;
	}
	String getSinger() {
		return "arjit";
		
	}
	short getListner() {
		return 5000;
	}
	void dislpay() {
		System.out.println("great singer");
	}
	
}