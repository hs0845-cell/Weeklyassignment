public class problem1 {
    public static void main(String[] args) {
        int pens=14;
        int students=3;
        int remaider = pens % students;
        int pens_per_stu= pens/students;
        
        System.out.println("The Pen Per Student is"+pens_per_stu+"and the remaining pen not distributed is"+remaider);

    }
}