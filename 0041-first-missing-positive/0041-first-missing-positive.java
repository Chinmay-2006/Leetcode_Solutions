class Solution {
    public int firstMissingPositive(int[] nums) {
        Arrays.sort(nums);
        int j = 1;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] < 1){
                continue;
            }
            if(i > 0 && nums[i] == nums[i-1]){
                continue;
            }
            if(nums[i] != j){
                return j;
            } else{
                j++;
            } 
        }
        return j;
    }
}