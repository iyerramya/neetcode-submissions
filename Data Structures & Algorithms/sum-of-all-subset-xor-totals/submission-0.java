class Solution {
    List<List<Integer>> res = new ArrayList<>();
    public int subsetXORSum(int[] nums) {
        return backtrack(0,0,nums);
    }

    private int backtrack(int i, int currentXor, int[] nums) {
        if(i == nums.length) {
             return currentXor;
        }

        int withElement = backtrack(i+1, currentXor^nums[i], nums);
        int withoutElement = backtrack(i+1, currentXor, nums);
        return withElement + withoutElement;
    } 
}