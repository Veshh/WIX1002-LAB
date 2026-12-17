public class Q1 {

    public static int triangularNumber(int n) {
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        return sum;
    }

    public static void main(String[] args) {
        System.out.println("First 20 triangular numbers:");
        for (int i = 1; i <= 20; i++) {
            System.out.print(triangularNumber(i) + (i < 20 ? ", " : "\n"));
        }
    }
}