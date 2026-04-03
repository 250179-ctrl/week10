package problem_1;

import java.util.Scanner;

public class SafeCalculator {
    static void main() {
        Scanner scanner= new Scanner(System.in);
        while (true){
           try{
               System.out.println("Enter first number(or 'exit)");
               String a=scanner.nextLine();
               if(a.equalsIgnoreCase("exit")){
                   System.out.println("Program ended");
                   break;
               }
               System.out.println("Enter the second number: ");
               String b=scanner.nextLine();
               int n1=Integer.parseInt(a);
               int n2=Integer.parseInt(b);
               System.out.println(n1/n2);
           }catch (ArithmeticException e){
               System.out.println("Error:Cannot divide by zero.Try again");
           }catch (NumberFormatException e){
               System.out.println("Error:Please enter valid numbers only");
           }
        }

    }

}
