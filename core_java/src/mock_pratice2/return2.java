package mock_pratice2;

public class return2 {

	public static void main(String[] args) {
		School first = new School();
		int second= first.student(12, 12);
		System.out.println(second);

	}

}
class School{
	int student (int a, int b) {
		return a*b;
	}
}