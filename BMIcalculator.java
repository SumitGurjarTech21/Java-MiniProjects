import java.util.*;
public class BMIcalculator{
    public  void  calculateBMI(String name , int age ,int heightInCm , int weightInKg){
    double heightInMeter = heightInCm /  100 ;
    double BMI = weightInKg / (heightInMeter * heightInMeter);
    if(BMI <= 18.5){
        System.out.print("Name : " + name +" \n age : "+age +" \n you are underweight");
    }else if(BMI > 18.5 && BMI <= 24.9){ 
        System.out.print("Name : " + name +"\n age : "+age +" \n you are Normal");
    }else if(BMI >24.9 && BMI <= 29.9){ 
        System.out.print("Name : " + name +" \nage : "+age +" \n you are overweight");
    }else{ 
        System.out.print("Name : " + name +" \nage : "+age +"  \n you are obsence");
    }
}
    public static void main(String[] abs){
  BMIcalculator obj = new BMIcalculator();
  Scanner sc = new Scanner(System.in);
  System.out.print("Enter your name :"); String name = sc.nextLine();
  System.out.print("Enter your Age :");int age = sc.nextInt();
  System.out.print("Enter you weight in Kg : "); int weightInKg = sc.nextInt();
  System.out.print("enter your height in cm :"); int heightInCm = sc.nextInt();
  obj.calculateBMI(name,age,heightInCm,weightInKg);
    }
}