public class pattern3 {
    public void pattern3(int n)
    {
        for (int j = 1; j<=n;j++)
        {
            for(int i = 1; i<=j;i++)
            {
                System.out.print(i);
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        pattern3 a = new pattern3();
        a.pattern3(5);
    }
    
}
