package Exception_handle;

public class throws1 {

	public static void main(String[] args) {
		    try {
		    	
		    
int age= 15;
if(age<18) {
	throw new Exception("&&&");
	
}
		    }catch(Exception ex){
		    	ex.getMessage();
		    	System.out.println(ex.getMessage());
		    	
		    }
System.out.println("****");
	}

}
