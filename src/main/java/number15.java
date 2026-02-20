import java.util.Scanner;
public class number15 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Number of invoices:\n ");
		int n = s.nextInt();
		s.nextLine();
		
		Invoice[] arr = new Invoice[n];
		System.out.println("Type the invoices: (each invoice MUST contain: number,description,quantity,price");
		for (int i =0; i<n; i++) {
			System.out.println("Invoice ("+(i+1)+"):");
			
			System.out.println("Number: ");
			String number = s.nextLine();
			
			System.out.println("Description: ");
			String description = s.nextLine();
			
			System.out.println("Quantity: ");
			int quantity = s.nextInt();
			
			System.out.println("Price: ");
			double price = s.nextDouble();
			s.nextLine();
			
			arr[i] = new Invoice(number,description,quantity,price);
		}
		
		for (Invoice inv : arr) {
			System.out.println("Invoice amount: "+inv.getInvoiceAmount());
		}
		
		s.close();

	}

}
