public class pattern9 {
    public void pattern9(int n) {
        // Upper pyramid
        for (int j = 1; j <= n; j++) {
            for (int i = 1; i <= n - j; i++) {
                System.out.print(" ");
            }
            for (int i = 1; i <= 2 * j - 1; i++) {
                System.out.print("*");
            }
            for (int i = 1; i <= n - j; i++) {
                System.out.print(" ");
            }
            System.out.println();
        }

       // Lower inverted pyramid (using j in scope)
        for (int j = n - 1; j >= 1; j--) {
            for (int i = 1; i <= n - j; i++) {
                System.out.print(" ");
            }
            for (int i = 1; i <= 2 * j - 1; i++) {
                System.out.print("*");
            }
            for (int i = 1; i <= n - j; i++) {
                System.out.print(" ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        pattern9 a = new pattern9();
        a.pattern9(5);
    }
}