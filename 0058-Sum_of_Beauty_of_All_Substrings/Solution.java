class Solution {
    public int beautySum(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        int n = s.length();
        int sum = 0;
        for(int i=0; i<n; i++){
            for(int j=i; j<n; j++){
                if(map.containsKey(s.charAt(j))){
                    map.put(s.charAt(j), map.getOrDefault(s.charAt(j), 0) + 1);
                }else{
                    map.put(s.charAt(j), 1);
                }
                int max = Integer.MIN_VALUE; 
                int min = Integer.MAX_VALUE;
                for(int value : map.values()){
                    if(value > max){
                        max = value;
                    }
                    if(value < min){
                        min = value;
                    }
                }
                sum = sum + (max-min);
            }
            map.clear();
        }
        return sum;
    }
}