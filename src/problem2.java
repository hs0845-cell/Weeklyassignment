import java.util.Scanner;
public class problem2 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter num1");
        double a= sc.nextDouble();
        System.out.println("Enter num2");
        double b=sc.nextDouble();
        System.out.println("Enter num3 ");
        double c=sc.nextDouble();
        double d=a + b *c;
        double e= a * b + c;
        double f= c + a / b;
        double g= a % b + c;
        System.out.println(" The results of Int Operations are " +d+","+e+","+f+"and " +g);
    }
}

