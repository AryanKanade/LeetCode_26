import java.util.*;

class Solution {
    int[] arr = {1,2,3,4,5,6,7,8,9};
    List<List<Integer>> result = new ArrayList<>();
    public List<List<Integer>> combinationSum3(int k, int n) {
        findCombination(arr, k, n, 0, new ArrayList<>());
        return result;
    }
    public void findCombination(int[] arr, int k, int target, int idx, List<Integer> sublist){
        if(target == 0 && sublist.size() == k){
            result.add(new ArrayList<>(sublist));
            return;
        }
        if(sublist.size() == k || target<0 || idx==arr.length){
            return;
        }
        sublist.add(arr[idx]);
        findCombination(arr, k, target-arr[idx], idx+1, sublist);
        sublist.remove(sublist.size()-1);
        findCombination(arr, k, target, idx+1, sublist);
    }
}