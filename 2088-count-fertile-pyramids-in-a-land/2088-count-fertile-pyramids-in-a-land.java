class Solution {
    int n;
    int m;
    public int cnt(int[][] grid){
        int res = 0;

        for(int i=1;i<n;i++){
            for(int j=1;j<m-1;j++){
                if (grid[i][j] == 1) {
                    grid[i][j] = Math.min(
                        grid[i - 1][j],
                        Math.min(grid[i - 1][j - 1], grid[i - 1][j + 1])
                    ) + 1;
                    res += grid[i][j] - 1;
                }
            }
        }
        return res;
    }
    public int countPyramids(int[][] grid) {
        n = grid.length;
        m = grid[0].length;
        int[][] copy = new int[n][m];
        for (int i = 0; i < n; i++) {
            copy[i] = grid[i].clone();
        }
        int res = cnt(grid);
        for(int i=0;i<n/2;i++){
            int[] temp = copy[i];
            copy[i] = copy[n - i - 1];
            copy[n - i - 1] = temp;
        }
        res += cnt(copy);
        return res;
    }
}