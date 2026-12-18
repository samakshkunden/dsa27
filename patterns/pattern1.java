class Solution {
    public void pattern1(int n) 
    {  
        for(int j = 1;j<=n;j++)
        {
        for(int i=1; i<=n;i++)
        {
            System.out.print("*");
        }
        System.out.println();

    }
    }
    public static void main (String[]args)
    {
        Solution onj = new Solution();
        onj.pattern1(5);
    }
}
