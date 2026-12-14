class Solution {
    public int countPyramids(int[][] grid) {
        int result = 0;
        result += countInverted(grid);
        rev(grid);
        result += countInverted(grid);
        return result;
    }
    public int countInverted(int[][] grid){
        int row = grid.length;
        int col = grid[0].length;
        int result = 0;

        int[][] dp = new int[row][col];

        for(int i = 0; i<grid.length; i++){
            dp[i] = grid[i].clone();
        }

        for(int i = 1; i<row; i++){
            for(int j = 1; j<col-1; j++){
                if(dp[i][j] > 0 && dp[i-1][j] > 0){
                    dp[i][j] = Math.min(dp[i - 1][j], Math.min(dp[i - 1][j - 1], dp[i - 1][j + 1])) + 1;
                    result += dp[i][j] - 1;
                }
            }
        }
        return result;
    }
    public void rev(int[][] grid){
        for(int i = 0; i<grid.length/2; i++){
            int[] temp = grid[i];
            grid[i] = grid[grid.length - 1 - i];
            grid[grid.length - 1 - i] = temp;
        }
    }
}