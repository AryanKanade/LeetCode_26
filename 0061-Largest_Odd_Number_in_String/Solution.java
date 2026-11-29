class Solution {
    public String largestOddNumber(String num) {
        int n = num.length();
        String res = "";
        for(int i=0; i<n; i++){
            if(num.charAt(i)%2 != 0){
                res = num.substring(0,i+1);
            }
        }
        return res;
    }
}