class Solution {
    public int[][] findFarmland(int[][] land) {
        int n=land.length;
        int m=land[0].length;
        List<int[]> ans=new ArrayList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(land[i][j]==1){
                    int er=i;
                    while(er+1<n && land[er+1][j]==1){
                        er++;
                    }
                    
                    int ec=j;
                    while(ec+1<m && land[i][ec+1]==1){
                        ec++;
                    }
                    ans.add(new int[]{i,j,er,ec});
                    int str=i;
                    while(str<=er){
                        for(int k=j;k<=ec;k++){
                            land[str][k]=0;
                        }
                        str++;
                    }
                }

            }
        }
        return ans.toArray(new int[ans.size()][]);
    }
}