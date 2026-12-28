package collection_framework;

import java.util.HashSet;
import java.util.TreeSet;
import java.util.LinkedList;

public class unique_ {
	public static void main(String[] args) {
		
		HashSet <Integer> number = new HashSet<>();
		
		number.add(50);
		number.add(10);
		number.add(40);
		number.add(20);
		number.add(30);
		number.add(50);
		  System.out.println("HashSet:" + number);
		  
		  //convert into treeset
		  TreeSet<Integer> Num= new TreeSet<> (number);
		  
		  System.out.println("TreeSet:"+ Num);
		  
		  //convert into Linkedlist
		  LinkedList<Integer> Num1 = new LinkedList<> (number);
		  System.out.println("LinkedList:"+ Num1);
		
		
		}


}
