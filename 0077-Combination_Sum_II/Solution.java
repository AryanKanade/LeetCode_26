import java.util.*;

class Solution {
    List<List<Integer>> result = new ArrayList<>();
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        reduceTarget(candidates, target, 0, new ArrayList<>());
        return result;
    }

    public void reduceTarget(int[] candidates, int target, int idx, List<Integer> sublist){
        if(target==0){
            result.add(new ArrayList<>(sublist));
            return;
        }
        for(int i=idx; i<candidates.length; i++){
            if(i>idx && candidates[i] == candidates[i - 1]){
                continue;
            }
            if(candidates[i]>target){
                break;
            }
            sublist.add(candidates[i]);
            reduceTarget(candidates, target - candidates[i], i+1, sublist);
            sublist.remove(sublist.size()-1);
        }
    }
}