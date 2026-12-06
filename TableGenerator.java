import java.util.Scanner;

public class TableGenerator {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int number, counter = 1;

        System.out.print("Enter table number: ");
        number = input.nextInt();

        while (counter <= 10) {

            System.out.println(
                number + " x " + counter + " = "
                + (number * counter)
            );

            counter++;
        }

        input.close();
    }
}

