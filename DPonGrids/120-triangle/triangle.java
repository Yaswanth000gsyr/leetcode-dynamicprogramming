class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n=triangle.size();
        int dp[][]=new int[n+1][n+1];
        for(int j=0;j<n;j++) dp[n-1][j]=triangle.get(n-1).get(j);
        for(int i=n-2;i>=0;i--){
            for(int j=i;j>=0;j--){
                int down=dp[i+1][j];
                int dia=dp[i+1][j+1];
                dp[i][j]=Math.min(down,dia)+triangle.get(i).get(j);
            }
        }
        return dp[0][0];
    }
    public static int f(int i,int j,List<List<Integer>> triangle,int dp[][]){
        int n=triangle.size();
        if(i==n-1) return triangle.get(i).get(j);
        if(dp[i][j]!=0) return dp[i][j];
        int down=f(i+1,j,triangle,dp);
        int dia=f(i+1,j+1,triangle,dp);
        return dp[i][j]=Math.min(down,dia)+triangle.get(i).get(j);
    }
}