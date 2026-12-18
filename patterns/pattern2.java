class Solution {
    public void pattern2(int n) 
    {  
        for(int j = 1;j<=n;j++)
        {
        for(int i=1; i<=j;i++)
        {
            System.out.print("*");
        }
        System.out.println();

    }
    }
    public static void main (String[]args)
    {
        Solution onj = new Solution();
        onj.pattern2(5);
    }
}
