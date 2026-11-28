import java.util.Scanner;

public class Activity2 {

    public static void main(String[] args) {

        System.out.println("************************************");
        System.out.println("MY CELL PHONE OVERAGE FEE");
        System.out.println("************************************");
        //get input
        Scanner input =  new Scanner(System.in);
        System.out.print("ENTER THE NUMBER OF EXCESS MINUTES: ");
        double minutes = input.nextDouble();

        //calculate
        double fee = minutes * 0.35;

        System.out.printf("OVERAGE FEE = RM%.2f",fee);
        System.out.println("\n");

        //display output
    }

}