class Solution {
    public int differenceOfSums(int n, int m) {
        int div=0,nod=0;
        for(int i=1;i<=n;i++){
            if(i%m==0){
                div+=i;
            }else{
                nod+=i;
            }
        }
        return nod-div;
    }
}