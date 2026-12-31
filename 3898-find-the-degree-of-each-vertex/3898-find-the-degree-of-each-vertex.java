class Solution {
    public int[] findDegrees(int[][] matrix) {
        int n=matrix.length;
        int[] ans=new int[n];
        for(int i=0;i<n;i++){
            int tot=0;
            for(int j=0;j<n;j++){
                tot+=matrix[i][j];
            }
            ans[i]=tot;
        }
        return ans;
    }
}