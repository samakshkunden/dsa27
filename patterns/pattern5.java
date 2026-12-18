public class pattern5 {
    public void pattern5(int n)
    {
        for(int j = n;j>=1;j--)
        {
            for (int i =1;i<=j;i++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        pattern5 r = new pattern5();
        r.pattern5(5);
        
    }
}
