

public class VIPCustomer extends Customer
{
	protected double discountRate = 15.0;
	public VIPCustomer(String name)
	{
		super(name);
	}
	
	public void calculateBill(double...prices)
	{
		double totalPrice =0;
		for(double price : prices)
		{
			if(price<0)
			{
				System.err.println("price cant be negative buddy :");
				System.exit(0);
			}
			
			totalPrice += price;
		}
			double discount = (totalPrice*discountRate)/100;
			double finalprice = totalPrice-discount;
			
			 System.out.println("The name is :"+name);
			 System.out.println("The total cost is "+ totalPrice);
			 System.out.println("Discount : "+discount);
			 System.out.println("Final price is "+ finalprice);
		
	}
	

}
