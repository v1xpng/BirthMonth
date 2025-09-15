import java.util.Scanner;

public class birthMonth {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("What is your birth month? Please enter a number between 1 and 12: ");

        if (in.hasNextInt()) {
            int month = in.nextInt();
            if (month >= 1 & month <= 12) {
                System.out.println("Your birth month is " + month + ".");
            } else
                System.out.println("Sorry, that is not a valid input. Please try again!");
        }
    }
}
