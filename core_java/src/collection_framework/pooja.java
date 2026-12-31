package collection_framework;
import java.util.List;
import java.util.ListIterator;
import java.util.ArrayList;
public class pooja {

	public static void main(String[] args) {

		bank  b1= new bank(101,"sbi");
		bank  b2= new bank(102,"bom");
		bank  b3= new bank(103,"axis");
		bank  b5= new bank(105,"urban");
		List<bank>list=new ArrayList<bank>();
		list.add(b1);
		list.add(b2);
		list.add(b3);
		list.add(b5);
		System.out.println(list);
		
		ListIterator<bank>itr=list.listIterator();
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
		System.out.println("++++++++++++++++++++++++++");
		while(itr.hasPrevious())
		{
			System.out.println(itr.previous());
		}
		System.out.println("***************************");
		
		bank b = new bank(104,"buldhana urban");
		ListIterator<bank>itr1=list.listIterator();
		while(itr1.hasNext())
		{
			bank bnk=itr1.next();
			if(bnk.code==103)
			{
				itr1.add(b);
			}
		}
		for (bank bank1 : list) {
			System.out.println(bank1);
			
		}
	}

}
class bank
{
	int code;
	String name;
	
	public bank(int code, String name) {
		super();
		this.code = code;
		this.name = name;
	}

	@Override
	public String toString() {
		return "bank [code=" + code + ", name=" + name + "]";
	}
	
}