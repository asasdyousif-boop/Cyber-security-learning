import java.util.Scanner;

public class whiles {
public static void main (String[] args)
{
    int number = (int)(Math.random()* 100);
//Declaration section
Scanner input = new Scanner (System.in);
System.out.println("Guess a majec number between 0 and 100\n");

int guess = -1;
while(guess != number){
    System.out.println("Enter your guess:  ");
    guess = input.nextInt();

    if( guess == number)
        System.out.println("Yes, the number is "+ number);
    
    else if( guess  > number)
        System.out.println("Your guess is too high");

    else 
        System.out.println("Your guess is too low");
}
}
}