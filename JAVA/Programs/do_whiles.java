import java.util.Scanner;

public class do_whiles {
public static void main (String[] args)
{
    int option;
int num1 = 20, num2 = 10;
Scanner input= new Scanner (System.in); 

do {
    System.out.println("Select an option from the MENU");
    System.out.println("1. Sum 2 numbers");
    System.out.println("2. Subtract 2 numbers");
    System.out.println("3. Divide 2 Numbers");
    System.out.println("0. Exit");

    option = input.nextInt();

    switch (option) {

        case 1:
            System.out.println("sum of the 2 numbers is " + (num1 + num2));
            break;

        case 2:
            System.out.println("subtract of the 2 numbers is " + (num1 - num2));
            break;

        case 3:
            System.out.println("Divide of the 2 numbers is " + (num1 / num2));
            break;

        case 0:
            System.out.println("Good bye");
            break;

        default:
            System.out.println("Invalid Option");
            break;
    }

} while (option != 0);

}
}
