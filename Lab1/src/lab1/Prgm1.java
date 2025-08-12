package lab1;
import java.until.scanner;

public class Prgm1 {

		// TODO Auto-generated method stub
	double bill_amount, discount, total_amount;
	  
	double bill_amount, discount, total_amount;
	  
	  
	  System.out.println("Enter Total Bill: ");
	  Scanner bill = new Scanner(System.in);
	  System.out.println("Enter GST amount: ");
	  Scanner gst = new Scanner(System.in);
	  System.out.println("Enter Maintainence amount: ");
	  Scanner maintainence = new Scanner(System.in);
	  
	  bill_amount = bill.nextDouble() + gst.nextDouble() + maintainence.nextDouble();
	  
	  
	  if(bill_amount > 1000) {
	   discount = bill_amount * 0.20;
	  }
	  else {
	   discount = bill_amount * 0.05;
	  }
	  
	  System.out.println("Discount Amount: " +discount);
	  total_amount = bill_amount - discount;
	  System.out.print("Total Bill: " +total_amount);
			}
		}

	}

}
