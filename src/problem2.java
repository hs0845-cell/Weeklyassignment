import java.util.Scanner;
public class problem2 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter 1st number");
        int num1=sc.nextInt();
        System.out.println("enter 2nd number");
        int num2=sc.nextInt();
        int sum=num1+num2;
        int diff=num1-num2;
        int product=num1*num2;
        int quotient=num1/num2;
        System.out.println("The addition, subtraction, multiplication, and division value of 2 numbers"+num1+"and"+num2+"is"+sum+","+diff+","+product+","+quotient);
    }
}

