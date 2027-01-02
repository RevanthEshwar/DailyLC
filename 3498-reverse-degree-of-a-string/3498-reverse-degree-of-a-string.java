class Solution {
    public int reverseDegree(String s) {
        int tot=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            int nu=123-(int)ch;
            tot+=nu*(i+1);
        }
        return tot;
    }
}