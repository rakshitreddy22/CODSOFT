import java.lang.*;
import java.util.*;
class atm{
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter the intial amount (in rupees only):");
        int intiala=s.nextInt();
        BankAccount ba=new BankAccount(intiala);
        while (true) { 
            System.out.println("Enter your choice from the below: ");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.println("Enter your choice");
            int ch=s.nextInt();
            if(ch==1){
                System.out.println("Available balance is: "+ba.getbalance());
            }
            else if(ch==2){
                System.out.println("Enter amount to be deposited: ");
                int amt=s.nextInt();
                ba.deposit(amt);
            }
            else if(ch==3){
                System.out.println("Enter amount to be withdrawn : ");
                int amt=s.nextInt();
                ba.withdraw(amt);
            }
            else if(ch==4){
                break;
            }
            else{
                System.out.println("Invalid choice! enter a valid choice");
            }
        }
    }
}

class BankAccount{
    int balance;
    BankAccount(int amount){
        if(amount>=0){
            this.balance=amount;
        }
    }
    public int getbalance(){
        return balance;
    }
    public void deposit(int amount){
        if(amount>=0){
            balance+=amount;
            System.out.println("Deposited amount "+ amount);
        }
        else{
            System.out.println("Enter amount getter than zero(0)");
        }
    }
    public void withdraw(int amount){
        if(amount>=0 && amount<=balance){
            balance-=amount;
            System.out.println("Withdrawn amount  :"+amount);
        }
        else{
            System.out.println("Insufficient balance");
        }
    }
}
