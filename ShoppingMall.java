import java.util.Scanner;

public class ShoppingMall 
{

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Please select the Customer Type to get additional Discount :");
		System.out.println("\n\n\n  1) General Customer ");
		System.out.println("  2) Prime Customer ");
		System.out.println("  3) VIP Customer ");
		Customer cust = null;
		
		System.out.println("Please enter your customer type :");
		int choice = Integer.parseInt(sc.nextLine());
		
		switch(choice)
		{
		case 1 :
		{
			System.out.println("Please enter your name :");
			String name = sc.nextLine();
			//name = sc.nextLine();
			cust = new GeneralCustomer(name);
			System.out.println("Enter your number of items :");
			int number = Integer.parseInt(sc.nextLine());
			
			double []numbers = new double[number]; 
			
			System.out.println("Please enter the item name and price :");
			
			for(int i =0;i<numbers.length;i++)
			{
				System.out.print(i+1+" Item name :");
				name = sc.nextLine();
				
				System.out.print("Item price : ");
				int price = Integer.parseInt(sc.nextLine());
				
				numbers[i]=price;
				
				
			}
			generateBill(cust,numbers);
			
		}
		break;
		
		case 2 :
		{
			System.out.println("Please enter your name :");
			String name = sc.nextLine();
			
			cust = new PrimeCustomer(name);
			System.out.println("Enter your number of items :");
			int number = Integer.parseInt(sc.nextLine());
			
			double []numbers = new double[number]; 
			
			System.out.println("Please enter the item name and price :");
			
			for(int i =0;i<numbers.length;i++)
			{
				System.out.print(i+1+" Item name :");
				name = sc.nextLine();
				
				System.out.print("Item price : ");
				int price = Integer.parseInt(sc.nextLine());
				
				numbers[i]=price;
				
				
			}
			generateBill(cust,numbers);
			
		}
		break;
		case 3 :
		{
			System.out.println("Please enter your name :");
			String name = sc.nextLine();
			cust = new VIPCustomer(name);
			System.out.println("Enter your number of items :");
			int number = Integer.parseInt(sc.nextLine());
			
			double []numbers = new double[number]; 
			
			System.out.println("Please enter the item name and price :");
			
			for(int i =0;i<numbers.length;i++)
			{
				System.out.print(i+1+" Item name :");
				name = sc.nextLine();
				
				System.out.print("Item price : ");
				int price = Integer.parseInt(sc.nextLine());
				
				numbers[i]=price;
				
				
			}
			generateBill(cust,numbers);
			
		}
		break;
		default :
		{
			System.err.println(" worng choice buddy ");
			System.exit(0);
		}
		
		}
         sc.close();
	}
		
		  public static void generateBill(Customer customer, double... prices)
		    {
		        System.out.println("Welcome to Hyderabad Mall :");
		    customer.calculateBill(prices);
		    System.out.println();
		    }
           
		   
}
