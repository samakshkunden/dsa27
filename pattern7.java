public class pattern7 {
    public void pattern7(int n)
    {
        for(int j = 1;j<=n;j++)
        {
            //space
            for(int i =1;i<=n-j;i++)
            {
                System.out.print(" ");
            }
            //star
            for(int i =1;i<=2*j-1;i++)
            {
                System.out.print("*");
            }
            //space
            for(int i =1;i<=n-j;i++)
            {
                System.out.print(" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        pattern7 a = new pattern7();
        a.pattern7(5);
    }
    
}
