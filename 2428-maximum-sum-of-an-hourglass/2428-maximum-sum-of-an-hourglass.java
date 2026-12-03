class Solution {
    public int maxSum(int[][] grid) {
        int[][] a = grid;
        int r = a.length;
        int c = a[0].length;
        
        int sum = 0, max = 0;
        for (int i = 0; i < r - 2; i++) {
            for (int j = 0; j < c - 2; j++) {
                sum = a[i][j] + a[i][j + 1] + a[i][j + 2] 
                    + a[i + 1][j + 1] 
                    + a[i + 2][j] + a[i + 2][j + 1] + a[i + 2][j + 2];
                max = Math.max(sum, max);
            }
        }

        return max;
    }
}
