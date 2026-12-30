class Solution {
    public int[] twoSum(int[] nums, int target) {
        int second;
        int[] arr = new int[2];
        Map <Integer, Integer> SUMS = new HashMap<>();
     for(int i = 0; i < nums.length; i++){
        second = target - nums[i];
        if(SUMS.containsKey(nums[i])){
            arr[1] = i;
            arr[0] = SUMS.get(nums[i]);
            return arr;
        }
        SUMS. put(second, i);
     }
     return arr; 
    }
}


