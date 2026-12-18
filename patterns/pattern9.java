public class pattern9 {
    public void pattern9(int n)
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
}
