import java.util.Scanner; 
public class simpleCalculater { 
public static void main(String[] args) {   
Scanner input = new Scanner(System.in);  
System.out.println("plz Enter number1");
 double number1=input.nextDouble();   
System.out.println("plz Enter number2"); 
double number2=input.nextDouble(); 
char ch; 
do{ 
System.out.println("Choose Operation +, -, *, /, % "); 
ch= input.next().charAt(0); 
} while ( (ch!='+')&&(ch!='-')&&(ch!='*')&&(ch!='/')&&(ch!='/')); 
if(ch == '+') 
System.out.println(number1 + number2); 
else if(ch == '-')  
System.out.println(number1 - number2); 
else if(ch == '/') 
System.out.println(number1 / number2); 
else if(ch == '*') 
System.out.println(number1 * number2);  
else if(ch == '%') 

System.out.println(number1 % number2); 
}
}
