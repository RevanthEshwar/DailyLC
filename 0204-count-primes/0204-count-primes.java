class Solution {
    public int countPrimes(int n) {
        boolean[] prime=new boolean[n];
        Arrays.fill(prime,true);

        int cnt=0;
        for(int i=2;i<n;i++){
            if(prime[i]){
                cnt++;
                for(int j=2*i;j<n;j+=i){
                    prime[j]=false;
                }
            }
        }
        return cnt;
        
    }
}