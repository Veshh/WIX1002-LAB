public class Q2 {

    public static void multiPrint(int n, char c) {
        for (int i = 0; i < n; i++) {
            System.out.print(c);
        }
    }

    public static void printTriangle(int height, char symbol) {
        for (int row = 1; row <= height; row++) {
            multiPrint(height - row, ' ');
            multiPrint(2 * row - 1, symbol);
            System.out.println();
        }
    }

    public static void printDiamond(int halfHeight, char symbol) {
        // Upper half (including middle row)
        for (int row = 1; row <= halfHeight; row++) {
            multiPrint(halfHeight - row, ' ');
            multiPrint(2 * row - 1, symbol);
            System.out.println();
        }
        // Lower half
        for (int row = halfHeight - 1; row >= 1; row--) {
            multiPrint(halfHeight - row, ' ');
            multiPrint(2 * row - 1, symbol);
            System.out.println();
        }
    }

    public static void main(String[] args) {
        System.out.println("Triangle:");
        printTriangle(5, '*');

        System.out.println("\nDiamond:");
        printDiamond(5, '*');
    }
}