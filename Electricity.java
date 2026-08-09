import java.util.*;
public class Electricity{
    public static void main(String[] abs){
        Scanner sc = new Scanner(System.in);
        System.out.println(" _ _ _ _ Electricity Bill Calculator _ _ _ _");
        System.out.print("Enter an Units : "); float unit = sc.nextFloat();
        if(unit <= 100){
            System.out.println("Total Elictricty bill : "+ (unit * 8));
        }else{
            System.out.println("Total Electricity bill :"+(unit * 10));
        }
    }
}