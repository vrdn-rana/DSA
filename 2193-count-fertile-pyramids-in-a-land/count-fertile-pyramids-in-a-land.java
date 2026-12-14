class Solution {
    public void reverse(int[][] grid,int n,int m){
        for(int i=0;i<n;i++){
            int st=0,lt=m-1;
            while(st<lt){
                int temp=grid[i][st];
                grid[i][st]=grid[i][lt];
                grid[i][lt]=temp;
                st++;
                lt--;
            }
        }
        for(int j=0;j<m;j++){
            int st=0,lt=n-1;
            while(st<lt){
                int temp=grid[st][j];
                grid[st][j]=grid[lt][j];
                grid[lt][j]=temp;
                st++;
                lt--;
            }
        }
    }
    public void solve(int r,int st,int lt,int[] count,int n,int m,int[][] grid){
        if(r==n) return;
        if(st<0 || lt==m) return;
        boolean flag=true;
        for(int i=st;i<=lt;i++){
            if(grid[r][i]==0) {
                flag=false;
                break;
            }
        }
        if(flag){
            count[0]++;
            solve(r+1,st-1,lt+1,count,n,m,grid);
        }
    }
    public int countPyramids(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int[] count=new int[1];
        count[0]=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==1){
                    solve(i+1,j-1,j+1,count,n,m,grid);
                }
            }
        }
        reverse(grid,n,m);
        
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==1){
                    solve(i+1,j-1,j+1,count,n,m,grid);
                }
            }
        }
        return count[0];
    }
}