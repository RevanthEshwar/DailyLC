class Solution {
    public boolean isMiddleElementUnique(int[] nums) {
        int mid=(nums.length)/2;
        int uni=nums[mid];
        int t=0;
        for(int i=0;i<nums.length;i++){
            if(uni==nums[i]){
                t++;
                if(t==2){
                return false;
                }
            }
        }
        return true;
    }
}