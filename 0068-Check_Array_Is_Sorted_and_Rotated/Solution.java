class Solution {
    public boolean check(int[] nums) {
        int count  = rotationBreak(nums, 0);
        if(count <= 1){
            return true;
        }else{
            return false;
        }
    }

    public int rotationBreak (int[] nums, int i){
        if(i == nums.length){
            return 0;
        }
        int count = 0;
        if(nums[i] > nums[(i + 1) % nums.length]){
            count = 1;
        }
        return count + rotationBreak(nums, i + 1);
    }
}