import java.util.Scanner; 

public class methods { 

public static int sum(int a,int b){
    return a+b;
}
public static int sub(int a,int b){
    return a-b;
}
public static int mod(int a,int b){
    return a%b;
}

public static void main(String [] args){
    int a,b;
  
    Scanner input = new Scanner(System.in);
        System.out.println("Enter a: ");
    a = input.nextInt();
        System.out.println("Enter b: ");
    b = input.nextInt();
    
     System.out.println("sum from a to b is "+ sum(a, b));
System.out.println("sub from a to b is "+ sub(a, b));
System.out.println("mod from a to b is "+ mod(a, b));


}
}
