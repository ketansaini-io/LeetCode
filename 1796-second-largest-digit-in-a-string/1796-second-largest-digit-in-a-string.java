class Solution {
    public int secondHighest(String s) {
        int[] arr= new int[10];
       for(int i=0;i<s.length();i++){
        if(s.charAt(i)-'0'<11)arr[s.charAt(i)-'0']++;
       }
       int dn=0;
       for(int i=0;i<10;i++){
        if(arr[i]>0){
            dn++;
        }
       }
       if(dn<2){
        return -1;
       }
       boolean foundfirst=false;
       for(int i=0;i<10;i++){
        if(arr[9-i]>0&&!foundfirst){
            foundfirst=true;
        }
        else if(arr[9-i]>0){
            return 9-i;
        }
       }
       return -1;
    }
}