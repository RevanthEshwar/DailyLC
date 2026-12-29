class Solution {
    public int finalValueAfterOperations(String[] operations) {
        int re=0;
        int len=operations.length;
        for(int i=0;i<len;i++){
            char st=operations[i].charAt(0);
            char ls=operations[i].charAt(2);
            if(st=='+'){
                ++re;
            }else if(st=='-'){
                --re;
            }else if(ls=='+'){
                re++;
            }else{
                re--;
            }
        }
        return re;
    }
}