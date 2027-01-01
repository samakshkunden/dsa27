public class pattern14 {
    public void pattern14(int n)
    {
        
        for (int i = 0;i < n; i ++)
        {
            for( char ch = 'A'; ch<= 'A'+i;ch++)
            {
                System.out.print(ch);
            }
            System.out.println();
        }
        
    }
    public static void main(String[] args) {
        pattern14 a = new pattern14();
        a.pattern14(5);
    }
}
