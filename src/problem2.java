import java.util.Scanner;
public class problem2 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter distance in ft");
        double feet= sc.nextDouble();
        double yards=feet/3;
        double miles=yards/1760;
        System.out.println("The distance in yards is"+yards+"while the distance in miles is"+miles);
    }
}

