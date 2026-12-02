import java.util.Scanner;
class BankApplication{
	private String customerName;
	private String Address;
	private long mobileNum;
	private double balance;
	BankApplication(String customerName, String Address, long mobileNum, double balance){
		this.customerName=customerName;
		this.Address=Address;
		this.mobileNum=mobileNum;
		this.balance=balance;
	}
	public void deposit(double amount){
		if(amount > 0){
			balance=balance+amount;
			System.out.println("Amount deposited sucessfully");
		}else{
			System.out.println("Invalid amount");
		}
	}
	public void withdraw(double amount){
if(amount >0 && amount <=balance){
balance=balance - amount;
System.out.println("Amount withdraw sucessfully");
}else{
System.out.println("Insufficient balance or Invalid ammount");
}
	}
	public void showbalance(){
		System.out.println("Current balance:" +balance);
	}
}
	public class BankProcess{
		public static void main(String[] args){
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter Customer Name;");
			String name=sc.nextLine();
			System.out.println("Enter Address:");
			String address=sc.nextLine();
			System.out.println("Enter mobileNum:");
			long phone=sc.nextLong();
			System.out.println("Enter Initial deposit:");
            double initialbalance=sc.nextDouble();
			BankApplication obj=new BankApplication(name, address, phone, initialbalance);
			int choice;
			do{
				System.out.println("1.deposit");
				System.out.println("2.withdraw");
				System.out.println("3.Show balance");
				System.out.println("4.Exit");
				System.out.println("Enter your choice:");
		choice=sc.nextInt();				
		       switch(choice){
			case 1: System.out.println("Enter deposit amount:");
			     double amount=sc.nextDouble();
				 obj.deposit(amount);
				 break;
			case 2:System.out.println("Enter withdraw amount:");
                  	double withdrawamount=sc.nextDouble();
                     obj.withdraw(withdrawamount);
         				break;
					case 3:  
					      obj.showbalance();
						   break;
						   case 4: System.out.println("Thank you for using Bank Application");
						     break;
							 default : System.out.println("Invalid choice");
			   }
		}while(choice !=4);
		sc.close();
		}
	
	
	}		    