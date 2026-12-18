public class pattern8 {
    public void pattern8(int n)
    {
        for(int j = 1;j<=n;j++)
        {
            //space
            for(int i =1;i<j;i++)
            {
                System.out.print(" ");
            }
            //star
            for(int i =0;i<=2*(n-j);i++)
            {
                System.out.print("*");
            }
            //space
            for(int i =1;i<j;i++)
            {
                System.out.print(" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        pattern8 a = new pattern8();
        a.pattern8(5);
    }
}
