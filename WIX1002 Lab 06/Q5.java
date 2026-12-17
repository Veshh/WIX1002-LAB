import java.util.Random;
import java.util.Scanner;

public class Q5 {

    public static boolean isProductEqual(int num1, int num2, int answer) {
        return answer == (num1 * num2);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();
        int score = 0;

        while (true) {
            int a = random.nextInt(13); // 0 to 12 inclusive
            int b = random.nextInt(13); // 0 to 12 inclusive

            System.out.println("Enter negative number to quit.");
            System.out.print(a + " x " + b + " = ");
            int userAnswer = input.nextInt();

            if (userAnswer < 0) {
                break;
            }

            if (isProductEqual(a, b, userAnswer)) {
                score++;
            }
        }

        System.out.println("Your Score is " + score);
        input.close();
    }
}