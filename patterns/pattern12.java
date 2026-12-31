public class pattern12 {
    public void pattern12(int n) {
        int spaces = 2*(n-1);
        for( int i = 1; i <=n; i++)
            {
                for(int j = 1;j<=i;j++)
                    {
                        System.out.print(j);
                    }
                for ( int j = 1;j <= spaces ;j++)
                    {
                        System.out.print(" ");
                        
                    }
                for(int j = i;j>=1;j--)
                    {
                        System.out.print(j);
                    }
                System.out.println();
                spaces = spaces - 2;
                
                
            }
        
}
    

    public static void main(String[] args) {
        pattern12 a = new pattern12();
        a.pattern12(4);
    }
}