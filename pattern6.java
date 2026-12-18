public class pattern6 {
    public void pattern6(int n)
    {
        for(int j = n;j>=1;j--)
        {
            for (int i =1;i<=j;i++)
            {
                System.out.print(i);
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        pattern6 r = new pattern6();
        r.pattern6(5);
        
    }
}
