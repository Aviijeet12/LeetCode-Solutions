class Solution {
    int[][] dir = {{-1,0},{1,0},{0,1},{0,-1}};
    ArrayList<int[]> res;
    int n;
    int m;
    int r2, c2;

    public void dfs(int[][] land, int i, int j){
        land[i][j] = 0;

        r2 = Math.max(r2,i);
        c2 = Math.max(c2,j);

        for(int[] d : dir){
            int i_ = i+d[0];
            int j_ = j+d[1];

            if(i_>=0&&j_>=0&&i_<n&&j_<m&&land[i_][j_]==1){
                dfs(land,i_,j_);
            }
        }
    }
    public int[][] findFarmland(int[][] land) {
        res = new ArrayList<>();
        n = land.length;
        m = land[0].length;

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(land[i][j]==1){
                    int r1 = i;
                    int c1 = j;
                    r2 = -1;
                    c2 = -1;

                    dfs(land,r1,c1);
                    res.add(new int[]{r1,c1,r2,c2});
                }
            }
        }
        return res.toArray(new int[res.size()][]);
    }
}