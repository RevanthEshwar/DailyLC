class Solution {
    public int countDigitOccurrences(int[] nums, int digit) {
        int len=nums.length;
        int tot=0;
        for(int i=0;i<len;i++){
            int x=nums[i];
            while(x>0){
                int c=x%10;
                if(c==digit){
                    tot++;
                }
                x=x/10;
            }
        }
        return tot;
    }
}