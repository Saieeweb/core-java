package collection_framework;
import java.util.List;
import java.util.ArrayList;
import java.util.ListIterator;


public class bank1 {

	public static void main(String[] args) {
		Bank b1 = new Bank(101,"RBI");
		Bank b2 = new Bank(102,"SBI");
		Bank b3 = new Bank(103,"URBAN");
		Bank b5 = new Bank(105,"BOM");
		List<Bank>list= new ArrayList<Bank>();
		list.add(b1);
		list.add(b2);
		list.add(b3);
		list.add(b5);
		
		System.out.println(list);
		ListIterator<Bank>itr=list.listIterator();
		System.out.println("_________________");
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
System.out.println("__________________");
while(itr.hasPrevious()) {
	System.out.println(itr.previous());
}
System.out.println("_______________________");

Bank b= new Bank(104,"kisan");
ListIterator<Bank>itr1=list.listIterator();
while(itr.hasNext())
{
	Bank ban=itr.next();
	if(ban.code==103)
	{
		itr1.add(b);
	}
}
for (Bank bank1 : list) {
	System.out.println(bank1);
}


	}
		
		
		
		
		
		
	}


class Bank{
	int code;
	String name;
	
	public Bank(int code, String name) {
		super();
		this.code = code;
		this.name = name;
	}

	@Override
	public String toString() {
		return "Bank [code=" + code + ", name=" + name + "]";
	}
	
		
			
		}
		
		
		
		
		
		
		
		
	
	
	
	
