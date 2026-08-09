import java.util.*;
public class IncomeTaxCalculator{
    public static void main(String[] abs){
        Scanner sc = new Scanner(System.in);
        System.out.println("_ _ _ _ Income Tax Calculator _ _ _ _");
        System.out.print("Enter  your Income : "); double income = sc.nextFloat();
        double tax;
        if(income <= 250000){
             tax = 0;
        }else if(income <= 50000){
            tax = (income - 250000)*0.05;
        }else if(income <= 1000000){
            tax = (250000*0.05)+((income - 500000)*0.20);
        }else{
            tax = (250000 * 0.05)+(500000 * 0.20)+((income - 1000000)*0.30);
        }
        System.out.println("Total Tax : "+tax);
    }
}