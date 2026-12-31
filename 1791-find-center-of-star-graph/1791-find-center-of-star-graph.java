class Solution {
    public int findCenter(int[][] edges) {
        int n=edges.length+2;
        int[] count=new int[n];
        for(int i=0;i<edges.length;i++){
            for(int j=0;j<edges[0].length;j++){

            count[edges[i][j]]++;
            }
        }
        int ans=0,max=0;
        for(int i=0;i<edges.length+2;i++){
            if(count[i]>max){
                max=count[i];
                ans=i;
            }
        }
        return ans;
    }
}