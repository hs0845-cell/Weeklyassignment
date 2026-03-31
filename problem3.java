import java.util.Scanner;
public class problem3 {
    public static void main(String[] args){
        Scanner SS= new Scanner(System.in);
        System.out.println("Enter name");
        String name=SS.nextLine();
        System.out.println("Enter from city");
        String f_city=SS.nextLine();
        System.out.println("Enter Via city");
        String v_city=SS.nextLine();
        System.out.println("Enter To city");
        String t_city=SS.nextLine();
        System.out.println("Distacne between from city to via city");
        double dist1=SS.nextDouble();
        System.out.println("Distacne between via city to To city");
        double dist2=SS.nextDouble();
        System.out.println("Time taken between first 2 cities in minutes");
        int time1=SS.nextInt();
        System.out.println("Time taken between last 2 cities in minutes");
        int time2=SS.nextInt();
        double total_dist=dist1+dist2;
        int total_time=time1+time2;
        int hrs= total_time/60;
        int min=total_time%60;
        System.out.println( "The Total Distance travelled by "+name+" from "+f_city+" to "+t_city+" via "+v_city+"is "+total_dist+" km and the Total Time taken is "+total_time+" minutes");
        System.out.println(hrs+" hours and "+min+" minutes");
    }
    
}

