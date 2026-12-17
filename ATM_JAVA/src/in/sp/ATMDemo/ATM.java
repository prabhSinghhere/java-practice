package in.sp.ATMDemo;

import java.util.Scanner;

abstract class ATM1
{
	double balance = 20000;
    abstract void MainBalance();

void currentbalance() {
   System.out.println("Current Balance "+balance);
     }
}

class ATM2 extends ATM1 {
  Scanner sc = new Scanner(System.in);
@Override

void MainBalance() {
while(true) {

	System.out.println("1. Check Balance");
	System.out.println("2. Deposit Balance");
	System.out.println("3. Withdraw Balance");
	System.out.println("4. Exit");
	System.out.println("Choose an option");

	int choice = sc.nextInt();

	switch(choice) {
	case 1:
		currentbalance();
		break;

	case 2:
		Deposit();
		break;

case 3:
	Withdraw();
	break;

case 4:
	System.out.println(" Thank you for using ATM");
	break;

default:
	System.out.println("Invalid choice");
}
}
}
 void Deposit() {
	 System.out.println("Enter the amount to be deposited");

	 double amount =sc.nextDouble(); 

if(amount>0) {
	balance += amount;
	System.out.println("Deposit Successful");
}
else
{
	System.out.println("Deposit failed");
}
}
 
 void Withdraw() {
	 System.out.println(" Enter the withdrawal amount");

	 double amount = sc.nextDouble();

if(amount>0 && amount<=balance)
{
	balance -= amount;
	System.out.println(" Withdrawal Successful");
}
else 
{
	System.out.println("Invalid amount: Enter a valid number");
}
}
}
public class ATM {
     public static void main(String[] args) {
    	 ATM2 at = new ATM2();
    	  
    	  at.MainBalance();
    	 
    			 }
}