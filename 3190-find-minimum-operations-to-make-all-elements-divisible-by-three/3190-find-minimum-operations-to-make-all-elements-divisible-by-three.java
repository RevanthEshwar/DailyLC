class Solution {
    public int minimumOperations(int[] nums) {
        int n=nums.length;
        int tot=0;
        for(int i=0;i<n;i++){
            tot+=Math.min(nums[i]%3,3-(nums[i]%3));
        }
        return tot;
    }
}