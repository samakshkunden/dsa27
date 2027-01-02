public class pattern22 {
    public void pattern22(int n) {
        int size = 2 * n - 1;

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                int top = i;
                int bottom = size - 1 - i;
                int left = j;
                int right = size - 1 - j;

                int nearest = Math.min(
                    Math.min(top, bottom),
                    Math.min(left, right)
                );

                int value = n - nearest;

                System.out.print(value + " ");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {
        pattern22 a = new pattern22();
        a.pattern22(5);
    }
}