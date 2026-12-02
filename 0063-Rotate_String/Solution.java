class Solution {
    public boolean rotateString(String s, String goal) {
        StringBuilder  sb = new StringBuilder(s);
        if (s.length() != goal.length()){
            return false;
        }
        if(s.equals(goal)){
            return true;
        }
        int j=0;
        while(j<s.length()){
            char temp = sb.charAt(0);
            for(int i=0; i<s.length()-1; i++){
                sb.setCharAt(i, sb.charAt(i+1));
            }
            sb.setCharAt(sb.length()-1, temp);
            if(sb.toString().equals(goal)){
                return true;
            }
            j++;
        }
        return false;
    }
}