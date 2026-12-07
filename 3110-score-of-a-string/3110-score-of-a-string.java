class Solution {
    public int scoreOfString(String s) {
        int len=s.length();
        int tot=0,sum=0;
        for(int i=0;i<len-1;i++){
            tot+=Math.abs((int)s.charAt(i)-(int)s.charAt(i+1));
        }
        return tot;
        
    }
}