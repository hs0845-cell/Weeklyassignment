import java.util.Scanner;
public class problem3 {
    public static void main(String[] args){
        Scanner SS= new Scanner(System.in);
        System.out.println("Enter the salary");
        int salary=SS.nextInt();
        System.out.println("Enter the Bonus");
        int bonus=SS.nextInt();
        int total=salary+bonus;
        System.out.println( "The salary is INR "+salary+" and bonus is INR "+bonus+". Hence Total Income is INR "+total);
    }
    
}

