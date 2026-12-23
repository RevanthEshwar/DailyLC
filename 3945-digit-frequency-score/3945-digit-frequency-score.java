class Solution {
    public int digitFrequencyScore(int n) {
        int res=0;
        int dup=n;
        while(n>0){
            res=res+(n%10);
            n=n/10;
        }
        return res;
    }
}