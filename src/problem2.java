import java.util.Scanner;
public class problem2 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter num1");
        int a= sc.nextInt();
        System.out.println("Enter num2");
        int b=sc.nextInt();
        System.out.println("Enter num3 ");
        int c=sc.nextInt();
        int d=a + b *c;
        int e= a * b + c;
        int f= c + a / b;
        int g= a % b + c;
        System.out.println(" The results of Int Operations are " +d+","+e+","+f+"and " +g);
    }
}

