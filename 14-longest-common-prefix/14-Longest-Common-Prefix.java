class Solution {
    public String longestCommonPrefix(String[] strs) {
        if(strs.length == 1){
            return strs[0];
        }
        Arrays.sort(strs);
        String st = "";
        int n = strs.length;
        String st1 = strs[0];
        String st2 = strs[n-1];
        for(int i=0;i<st1.length();i++){
            if(st2.length() >= i && st2.charAt(i) == st1.charAt(i)){
                st += st2.charAt(i) + "";
            }else{
                return st;
            }
           
        }
        return st;
        
    }
}