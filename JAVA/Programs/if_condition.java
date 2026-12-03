import java.util.Scanner;

public class if_condition {
 public static void main(String[] args) {
   Scanner input = new Scanner(System.in);
int num1, num2;
System.out.println(" Enter Number 1 , Number2 "); 
num1= input.nextInt();
num2= input.nextInt();
if ( num1 == num2 )
System.out.println ("Both Are Equal ");
 else if (num1 > num2 )
System.out.println("Number 1 is greater than number 2 ");
else
System.out.println ("Number 2 is greater than number 1 ");
} }