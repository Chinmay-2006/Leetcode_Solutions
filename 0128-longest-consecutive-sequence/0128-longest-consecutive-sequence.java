class Solution {
    public int longestConsecutive(int[] nums) {
        // edge case 
        if(nums == null || nums.length == 0){
            return 0;
        }
        // 1. Hashset creation
        HashSet<Integer> arr = new HashSet<>();
        for(int i = 0; i < nums.length; i++){
            arr.add(nums[i]);
        }
        // 2. intialize variables
        int longest = 0;
        for(int num : arr){
            // if condition to check
            if(!arr.contains(num -1)){
                int count = 1;
                int current = num;

                // while loop to check longest sequence
                while(arr.contains(current + 1)){
                    current++;
                    count++;
                }
                longest = Math.max(longest, count);
            }
        }
        return longest;
    }
}