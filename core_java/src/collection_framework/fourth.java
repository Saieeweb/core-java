package collection_framework;
import java .util.ArrayList;

public class fourth {

public static void findAll (ArrayList <Product> list) {
	for (Object obj : list) {
		
	}
	}
public static void findProductsByCategory (ArrayList<Product> list,String category) {
	for (Product pro : list) {
		if (pro.getCategory().equalsIgnoreCase(category)) {
			System.out.println(pro);
		}
	}
}
public static void findProductByName(ArrayList<Product> list, String name) {
	ArrayList<Product> found = new ArrayList<Product>();
for (Product pro : list) {
	if (pro.getName().equalsIgnoreCase(name)) {
       found .add(pro);
        
	
}

}
if (found.size()>0) {
	for (Product product:found) {
		System.out.println(product);
	}
}
else {
    System.out.println("No Products Available By this Name");
	}
}
public static void main(String[] args) 
{
	Product p1 = new Product();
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


ArrayList<Product> allproducts = new ArrayList<Product>();
allproducts.add(p1);
allproducts.add(p2);
allproducts.add(p3);
allproducts.add(p4);
allproducts.add(p5);
allproducts.add(p6);
allproducts.add(p7);
allproducts.add(p8);
allproducts.add(p9);
allproducts.add(p10);
allproducts.add(p11);
allproducts.add(p12);
allproducts.add(p13);
allproducts.add(p14);
allproducts.add(p15);
allproducts.add(p16);
allproducts.add(p17);
allproducts.add(p18);
allproducts.add(p19);
allproducts.add(p20);


System.out.println("***** 1. Print All Products *****");

System.out.println("\n***** 2. Print Products by category *****");

System.out.println("\n***** 3. Print Products by Name *****");

findProductsByCategory(all)
}
}



