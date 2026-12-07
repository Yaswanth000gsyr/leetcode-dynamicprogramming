class Solution {
    public int uniquePaths(int m, int n) {
        int grid[][]=new int[m+1][n+1];
        for(int i=0;i<m;i++){
            grid[i][0]=1;
        }
        for(int j=0;j<n;j++){
            grid[0][j]=1;
        }
        for(int i=1;i<m;i++){
            for(int j=1;j<n;j++){
                int left=grid[i-1][j];
                int right=grid[i][j-1];
                grid[i][j]=left+right;
            }
        }
        return grid[m-1][n-1];
    }
}