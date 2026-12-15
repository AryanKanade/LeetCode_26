import java.util.*;

class Solution {
    List<List<Integer>> res = new ArrayList<>();
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        findSubsets(candidates, target, 0, new ArrayList<>());
        return res;
    }

    public void findSubsets(int[] candidates, int target, int index, List<Integer> sublist){
        if(target == 0){
            res.add(new ArrayList<>(sublist));
            return;
        }
        if(index==candidates.length || target < 0){
            return;
        }
        sublist.add(candidates[index]);
        findSubsets(candidates, target - candidates[index], index, sublist);
        sublist.remove(sublist.size()-1);
        findSubsets(candidates, target, index+1, sublist);
    }
}