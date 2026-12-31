public class pattern11 {
    public void pattern11(int n) {
        int start = 1;
        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) {
                start = 1;
            } else {
                start = 0;
            }
            for (int j = 0; j <= i; j++) {
                System.out.print(start);
                start = 1 - start;
            }
            System.out.println();
        } // closes for (i)
    }     // closes pattern9() method

    public static void main(String[] args) {
        pattern11 a = new pattern11();
        a.pattern11(5);
    }     // closes main()
}         // closes class pattern9