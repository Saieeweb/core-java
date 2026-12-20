package mock_pratice2;

public class switch2 {

	public static void main(String[] args) {

		
		int a = 10;
		int b = 5;
		char operator = '/';
		
		switch (operator) {
		case '+':
			System.out.println(a+b);
			break;
			
		case '-':
		System.out.println(a-b);
		break;
		
		case '*':
		System.out.println(a*b);
		break;
		
		case '/':
			System.out.println(a/b);
			break;
			
			default:
				System.out.println("invalid operator");
		}
	}

}
