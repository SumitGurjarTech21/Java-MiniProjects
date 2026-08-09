import java.util.*;
public class Calculator{
    public void add(double a , double b){
        System.out.println(a+" + "+b+" = "+(a+b));
    }
    public void difference(double a , double b){
        System.out.println(a+" - "+b+" = "+(a-b));
    }
    public void product(double a , double b){
        System.out.println(a+" * "+b+" = "+(a*b));
    }
    public void division(double a , double b){
        System.out.println(a+" / "+b+" = "+(a/b));
    }
    public static void main(String[] abs){
    Scanner sc = new Scanner(System.in);
    Calculator obj = new Calculator();
    System.out.println("_ _ _ Basic Calculator _ _ _");
    System.out.println("1. Additon(+)");
    System.out.println("2. Difference(-) ");
    System.out.println("3. Product(*)");
    System.out.println("4. Division(/) ");
     String ch;
    do{
    System.out.print("Enter number 1 :"); double a = sc.nextDouble();
    System.out.print("Enter number 2 :"); double b = sc.nextDouble();
    System.out.print("Enter Your Choice(1-4): "); int choice = sc.nextInt();
    
    switch(choice){
        case 1: obj.add(a,b);
        break;
        case 2:obj.difference(a,b);
        break;
        case 3:obj.product(a,b);
        break;
        case 4:obj.division(a,b);
        break;
        default : System.out.print("Invalid Choice");
    }
    System.out.print("Do you want to continue (y/n) : "); ch = sc.next();
    }while(ch.equals("y"));
    }
}