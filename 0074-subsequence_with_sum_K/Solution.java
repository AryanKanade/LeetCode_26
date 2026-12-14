class Solution {
    public boolean checkSubsequenceSum(int[] nums, int k) {
        boolean ans = checkSum(nums, k, 0, 0);
        return ans;
    }

    public boolean checkSum(int[] nums, int k, int idx, int sum){
        if(sum == k){
            return true;
        }else if(idx >= nums.length){
            return false;
        }
        sum += nums[idx];
        if(checkSum(nums , k, idx+1, sum)){
            return true;
        }
        sum -= nums[idx];
        if(checkSum(nums, k , idx+1, sum)){
            return true;
        }
        return false;
    }
}