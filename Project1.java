/*
 * Name: Juliana Bruno
 * Project: 1
 * Title: Project1.java
 * Summary: Cashier enters groceries, cost, and quantity for a receipt
 * Date: 9/22/24
 */

import java.util.Scanner;

public class Project1 {

	public static void main(String[] args) {

		Scanner keyboard = new Scanner(System.in);
		
		System.out.println("Enter the name of item 1: ");
		String item1Name = keyboard.nextLine();
		
		System.out.println("Enter the cost of item 1: ");
		double item1Cost = keyboard.nextDouble();
		
		System.out.println("Enter the quantity of item 1: ");
		int item1Quantity = keyboard.nextInt();
		keyboard.nextLine();  //Gabriella and I had the same question about this and she joined the Open Lab and explained it to me
		double item1Total = item1Cost * item1Quantity;
		
		
		
		System.out.println("Enter the name of item 2: ");
		String item2Name = keyboard.nextLine();
		
		System.out.println("Enter the cost of item 2: ");
		double item2Cost = keyboard.nextDouble();
		
		System.out.println("Enter the quantity of item 2: ");
		int item2Quantity = keyboard.nextInt();
		keyboard.nextLine();
		double item2Total = item2Cost * item2Quantity;
		
		
		System.out.println("Enter the name of item 3: ");
		String item3Name = keyboard.nextLine();
		
		System.out.println("Enter the cost of item 3: ");
		double item3Cost = keyboard.nextDouble();
		
		System.out.println("Enter the quantity of item 3: ");
		int item3Quantity = keyboard.nextInt();
		keyboard.nextLine();
		double item3Total = item3Cost * item3Quantity;
		
		
		System.out.println();
		System.out.printf("%40s", "Purchase Receipt");
		System.out.println();
		System.out.println("---------------------------------------------------------------");
		System.out.printf("%-30s %10s %10s %10s", "Item", "Quantity", "Cost", "Total");
		System.out.println();
		
		System.out.printf("%-30s %10s %10.2f %10.2f",item1Name, item1Quantity, item1Cost, item1Total);
		System.out.println();
		
		System.out.printf("%-30s %10s %10.2f %10.2f",item2Name, item2Quantity, item2Cost, item2Total);
		System.out.println();
		
		System.out.printf("%-30s %10s %10.2f %10.2f",item3Name, item3Quantity, item3Cost, item3Total);
		System.out.println();
		
		double subtotal = item1Total + item2Total + item3Total;
		System.out.println();
		System.out.printf("%-10s %52.2f", "Subtotal", subtotal);
		System.out.println();
		System.out.println("---------------------------------------------------------------");

		double salesTax = subtotal * 0.0625;
		System.out.printf("%-10s %52.2f", "Sales Tax", salesTax);
		System.out.println();
		
		double total = subtotal + salesTax;
		System.out.printf("%-10s %52.2f", "Total", total);
		System.out.println();
		
		System.out.printf("%50s", "Thank you for shopping with us today!");
		
/* Output
Enter the name of item 1: 
chocolate chips
Enter the cost of item 1: 
2.99
Enter the quantity of item 1: 
3
Enter the name of item 2: 
bread
Enter the cost of item 2: 
3.99
Enter the quantity of item 2: 
2
Enter the name of item 3: 
mac and cheese
Enter the cost of item 3: 
3.50
Enter the quantity of item 3: 
5

                        Purchase Receipt
---------------------------------------------------------------
Item                             Quantity       Cost      Total
chocolate chips                         3       2.99       8.97
bread                                   2       3.99       7.98
mac and cheese                          5       3.50      17.50

Subtotal                                                  34.45
---------------------------------------------------------------
Sales Tax                                                  2.15
Total                                                     36.60
             Thank you for shopping with us today!
 */
	}

}
