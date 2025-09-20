import java.util.Scanner;
public class Consol_calc {
    public static void main(String[] args){
        float a,b;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter first number:");
        a=sc.nextFloat();
        System.out.println("Enter second number:");
        b=sc.nextFloat();
        sc.nextLine();
        String op;
        System.out.println("Enter the operation (+,-,*,/) :");
        op=sc.nextLine();
        switch (op) {
            case "+":
                System.out.println("Addition: "+(a+b));
                break;
            case "-":
                System.out.println("Addition: "+(a-b));
                break;
            case "*":
                System.out.println("Addition: "+(a*b));
                break;
            case "/":
                System.out.println("Addition: "+(a/b));
                break;
            default:
                break;
        }
        // System.out.println("Addition: "+(a+b));
        // System.out.println("Subtraction: "+(a-b));
        // System.out.println("Multiplication: "+(a*b));
        // System.out.println("Division: "+(a/b));
        sc.close();
        }
}
