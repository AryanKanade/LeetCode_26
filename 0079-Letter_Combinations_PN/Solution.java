import java.util.*;

class Solution {
    List<String> list = new ArrayList<>();
    HashMap<Character, String> map = new HashMap<>();
    public List<String> letterCombinations(String digits) {
        map.put('2',"abc");
        map.put('3',"def");
        map.put('4',"ghi");
        map.put('5',"jkl");
        map.put('6',"mno");
        map.put('7',"pqrs");
        map.put('8',"tuv");
        map.put('9',"wxyz");
        if(digits.length() == 0){
            return new ArrayList<>();
        }
        StringBuilder sb = new StringBuilder();
        allCombination(digits, 0, sb);
        return list;
    }

    public void allCombination(String digits, int idx, StringBuilder sb){
        if(idx >= digits.length()){
            list.add(sb.toString());
            return;
        }
        char ch = digits.charAt(idx);
        String str = map.get(ch);
        for(int i=0; i<str.length(); i++){
            sb.append(str.charAt(i));
            allCombination(digits, idx+1, sb);
            sb.deleteCharAt(sb.length()-1);
        }
    }
}