import java.util.*;
public class ATM{
    public static void main(String[] abs){
        Scanner sc = new Scanner(System.in);
        System.out.println("_ _ _ _ Welcome to ATM _ _ _ _");
        System.out.println("1.Check Balance");
        System.out.println("2.Withdraw");
        System.out.println("3.Deposit");
        int balance = 0;
        String c ;
        
        do{
             System.out.print("Enter the choice(1-3) : "); int ch = sc.nextInt();
             switch(ch){
            case 1:System.out.println("Current Balance : "+balance);
            break;
            case 2: System.out.print("enter the amount :"); int amount = sc.nextInt();
                if(balance == 0){
                System.out.print("your current balance is zero.... \n First Deposit");
            }else if(balance < amount){
                System.out.println("Insufficient balance");
            }else{
                balance -= amount;
                System.out.println("Amount has been debited \n Current balance :"+balance);
            }
            break;
            case 3: System.out.print("enter an amount to be deposited : "); int money = sc.nextInt();
                    balance += money;
                    System.out.println("an amount has been credited.\n Current balance :"+balance);
                    break;
            default : System.out.print("invalid choice");

 }
 System.out.print("do you want to continue(y/n)...");
  c=sc.next();
        }while(c.equals("y"));
    }
}