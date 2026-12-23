package collection_framework;
import java .util.ArrayList;


public class task2 {
	public static void findAll(ArrayList<Product> list) {

        for (Product pro : list) {
            System.out.println(pro);
        }
    }
//find products by category

public static void findProductsByCategory(
		ArrayList<Product> list, String category) {
	for (Product pro : list) {
		if (pro.getCategory().equalsIgnoreCase(category)) {
			System.out.println(pro);
		}
	}
	}
//find product by name
public static void findProductsByName(
		ArrayList <Product> list,String name) {
	
	ArrayList<Product> found = new ArrayList<Product>();
	for (Product pro : list) {
		if (pro.getName().equalsIgnoreCase(name)) {
			found.add(pro);
		}
	}
	if (found.size()>0) {
		for(Product product : found) {
			System.out.println(product);
		}
	}else {
		System.out.println("No Product Available By This Name");
	}
	
}
public static void main(String[] args) {
    Product p1 = new Product(1,"samsung","Electronic",2000);
	Product p2 = new Product(2, "iPhone 17 Pro", "Electronics", 145000);
	Product p3 = new Product(3, "Dell Inspiron 15", "Laptop", 65000);
	Product p4 = new Product(4, "HP Pavilion", "Laptop", 72000);
	Product p5 = new Product(5, "Nike Air Max", "Footwear", 8500);
	Product p6 = new Product(6, "Adidas Ultraboost", "Footwear", 12000);
	Product p7 = new Product(7, "Samsung Galaxy Buds", "Electronics", 12000);
	Product p8 = new Product(8, "Sony Headphones", "Electronics", 18000);
	Product p9 = new Product(9, "MacBook Air M4", "Laptop", 115000);
	Product p10 = new Product(10, "Lenovo ThinkPad", "Laptop", 95000);
	Product p11 = new Product(11, "Puma Running Shoes", "Footwear", 6500);
	Product p12 = new Product(12, "Reebok Classic", "Footwear", 5500);
	Product p13 = new Product(13, "LG Smart TV", "Television", 55000);
	Product p14 = new Product(14, "Samsung 4K TV", "Television", 75000);
	Product p15 = new Product(15, "OnePlus 13", "Electronics", 68000);
	Product p16 = new Product(16, "Realme GT 7", "Electronics", 42000);
	Product p17 = new Product(17, "Sony Bravia", "Television", 95000);
	Product p18 = new Product(18, "Mi Smart TV", "Television", 38000);
	Product p19 = new Product(19, "Boat Smartwatch", "Accessories", 3500);
	Product p20 = new Product(20, "Noise Smartwatch", "Accessories", 4500);


	ArrayList<Product> allproduct = new ArrayList<Product>();

	//All Product Objects
	
	allproduct.add(p1);
	
	allproduct.add(p2);

	allproduct.add(p3);
	
	allproduct.add(p4);

	allproduct.add(p5);
	allproduct.add(p6);

	allproduct.add(p7);

	allproduct.add(p8);

	allproduct.add(p9);

	allproduct.add(p10);

	allproduct.add(p11);

	allproduct.add(p12);

	allproduct.add(p12);

	allproduct.add(p13);

	allproduct.add(p14);

	allproduct.add(p15);

	allproduct.add(p16);

	allproduct.add(p17);

	allproduct.add(p18);

	allproduct.add(p19);	
	allproduct.add(p20);


	
	
	System.out.println("1.Print ALl Products");
	findAll(allproduct);

System.out.println("2.Print Products By Category");
findProductsByCategory(allproduct, "electronics");

System.out.println("3.print Products by name");
findProductsByName(allproduct, "samsung ");
}
}
