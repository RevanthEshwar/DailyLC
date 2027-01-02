class Solution {
    public int secondHighest(String s) {
        int la=-1;
        int se=-1;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                int num=ch-'0';
                if(num>la){
                    se=la;
                    la=num;
                }else if(num>se && num<la){
                    se=num;
                }
            }
        }
        return se;
    }
}