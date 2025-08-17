
public class Customer 
{
	 protected String name;
	 
	 public Customer(String name)
	 {
		 if(name == null || name.isEmpty())
		 {
			 System.err.println("Name cant be blank or null buddy");
			 System.exit(0);
		 }
		 this.name=name;
	 }
	 
	 public void calculateBill(double ... prices)
	 {
		 double totalBill =0;
		 for(double price : prices)
		 {
			 if(price<0)
			 {
				 System.err.println("Price can't be negative buddy ");
				 System.exit(0);
			 }
			 totalBill+=price;
			 
			 
		 }
		 System.out.println("The name is :"+name);
		 System.out.println("The total cost is "+ totalBill);
		 System.out.println("Discount : there is no discount for regular customer");
	 }

}
