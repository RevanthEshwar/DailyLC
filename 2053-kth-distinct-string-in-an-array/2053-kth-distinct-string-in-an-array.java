class Solution {
    public String kthDistinct(String[] arr, int k) {
        List<String> list=new ArrayList<>();
        int len=arr.length;
        
        for(int i=0;i<len;i++){
            int fl=0;
            for(int j=0;j<len;j++){
                if(arr[i].equals(arr[j])){
                    fl++;
                }
            }
            if(fl==1){
                list.add(arr[i]);
            }
        }
        if(list.size()<k){
            return "";
        }
        return (String)list.get(k-1);
    }
}