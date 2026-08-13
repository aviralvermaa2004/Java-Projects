import java.util.Scanner;

public class HiLo {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("-----------------------");
        System.out.println("HI-LO GUESSING GAME");
        System.out.println("-----------------------");

        int secretNumber = (int) (Math.random() * 100) + 1;

        int guess = 0;
        while (guess != secretNumber) {

            System.out.print("Enter your guess: ");
            guess = sc.nextInt();

            if (guess < secretNumber) {

                System.out.println("Too Low!");

            } else if (guess > secretNumber) {

                System.out.println("Too High!");

            } else {

                System.out.println("Correct! 🎉");
            }
        }

        sc.close();
    }
}