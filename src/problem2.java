import java.util.Scanner;
public class problem2 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the price per unit");
        double price= sc.nextDouble();
        System.out.println("Enter quantity");
        int qty=sc.nextInt();
        double total=price*qty;
        System.out.println("The total purchase price is INR "+total+"if the quantity "+qty+"and unit price is INR "+price);
    }
}

