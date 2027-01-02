public class pattern19 {
    public void pattern19(int n)
    {
        int spaces = 0;
for (int i = 0; i < n; i++) {
    //stars
    for (int j = 0; j < n - i; j++) {
        System.out.print("*");
    }
    //spaces
    for (int j = 0; j < spaces; j++) {
        System.out.print(" ");
    }
    //stars 
    for (int j = 0; j < n - i; j++) {
        System.out.print("*");
    }

    spaces += 2;
    System.out.println();
}
int iniS = 2 * n - 2;
for (int i = 1; i <= n; i++) {
    // left stars
    for (int j = 1; j <= i; j++) {
        System.out.print("*");
    }
    // middle spaces
    for (int j = 0; j < iniS; j++) {
        System.out.print(" ");
    }
    // right stars
    for (int j = 1; j <= i; j++) {
        System.out.print("*");
    }
    iniS -= 2;
    System.out.println();
}
        }
    public static void main(String[] args) {
        pattern19 a = new pattern19();
        a.pattern19(5);
    }
}
