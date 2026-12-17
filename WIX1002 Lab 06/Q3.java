import java.util.Scanner;

public class Q3 {

    // Method that accepts an array of 10 integers and reverses the array order
    public static void reverseArray(int[] arr) {
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter 10 integers:");
        String line = input.nextLine().trim();

        int[] numbers = new int[10];
        boolean hasSpaces = line.contains(" ");

        if (hasSpaces) {
            // Spaced input: "1 2 3 4 5 6 7 8 9 0"
            String[] parts = line.split("\\s+");
            for (int i = 0; i < numbers.length && i < parts.length; i++) {
                numbers[i] = Integer.parseInt(parts[i]);
            }
        } else {
            // Attached input: "1234567890"
            for (int i = 0; i < numbers.length && i < line.length(); i++) {
                numbers[i] = line.charAt(i) - '0';
            }
        }

        reverseArray(numbers);

        System.out.println("\nReversed:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]);
            if (hasSpaces && i < numbers.length - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();

        input.close();
    }
}