class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for( Integer k: nums){
            if(!seen.add(k)){
                return true;
            }
        }
        return false;
    }
}