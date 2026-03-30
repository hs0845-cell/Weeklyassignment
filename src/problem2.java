import java.util.Scanner;
public class problem2 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter base");
        int base=sc.nextInt();
        System.out.println("enter height");
        int height=sc.nextInt();
        double area_cm= 0.5*base*height;
        double area_in= area_cm*2.54;
        System.out.println("The Area of the triangle in sq in is"+area_in+"and sq cm is"+area_cm);
    }
}

