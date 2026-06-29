package bipin;

import java.util.Scanner;

public class shopping {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc = new Scanner(System.in);
System.out.println("Enter item name.");
String item = sc.nextLine();
System.out.println("Enter price");
int price=sc.nextInt();
System.out.println("Enter quantity");
int quantity =sc.nextInt();
int total =price * quantity;

System.out.println("Item:"+item);
System.out.println("Price:"+price+"Rs");
System.out.println("Quantity:"+quantity+"kg");
System.out.println("Total:"+total+"Rs");
sc.close();
	}

}
