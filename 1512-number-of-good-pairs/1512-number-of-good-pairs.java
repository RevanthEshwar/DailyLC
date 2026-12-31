class Solution {
    public int numIdenticalPairs(int[] nums) {
        int max=0;
        for(int i=0;i<nums.length;i++){
            max=Math.max(max,nums[i]);
        }
        int[] a=new int[max+1];
        for(int i=0;i<nums.length;i++){
            a[nums[i]]++;
        }
        int tot=0;
        for(int i=0;i<=max;i++){
            int n=a[i];
            tot+=((n*(n-1))/2);
        }
        return tot;
    }
}