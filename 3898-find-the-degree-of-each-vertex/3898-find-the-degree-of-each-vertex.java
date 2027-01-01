class Solution {
    public int[] findDegrees(int[][] matrix) {
        int[] ans= new int[matrix.length];
        for(int i=0;i<matrix.length;i++){
            int k=0;
            for(int j=0;j<matrix.length;j++){
                k+=matrix[i][j];
            }
            ans[i]=k;
        }
        return ans;
    }
}