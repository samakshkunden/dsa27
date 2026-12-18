public class pattern4 {
     public void pattern4(int n)
    {
        for (int j = 1; j<=n;j++)
        {
            for(int i = 1; i<=j;i++)
            {
                System.out.print(j);
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        pattern4 a = new pattern4();
        a.pattern4(5);
    }
}
