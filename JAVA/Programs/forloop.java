import java.util.Scanner;

public class forloop {
public static void main (String[] args)
{
    Scanner input= new Scanner (System.in); 
    int grade=0, sum=0;
for (int counter =1 ; counter <=6 ; counter ++)
{
System.out.println("Enter Grade "); 
grade = input.nextInt();
sum += grade;
}
System.out.println ("The Average grades is " +( sum/6));
}
} 
