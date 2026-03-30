public class problem1 {
    public static void main(String[] args) {
        double fee=125000;
        int discout_percent=10;
        double discout = (fee * 0.1);
        double finalfee= fee-discout;
        System.out.println(" The discount amount is INR"+discout+"and final discounted fee is INR"+finalfee);

    }
}