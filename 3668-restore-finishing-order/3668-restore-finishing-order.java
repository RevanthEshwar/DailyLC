class Solution {
    public int[] recoverOrder(int[] order, int[] friends) {
        HashSet<Integer> set=new HashSet<>();
        for(int x:friends){
            set.add(x);
        }
        int[] res=new int[friends.length];
        int k=0;
        int len=order.length;
        for(int i=0;i<len;i++){
            if(set.contains(order[i])){
                res[k]=order[i];
                k++;
            }
        }
        return res;
    }
}