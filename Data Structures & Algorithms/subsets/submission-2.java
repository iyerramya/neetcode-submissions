class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        backtrack(0, new ArrayList<>(), res, nums);
        return res;
    }

    private void backtrack(int i, List<Integer> list, List<List<Integer>> res, int[] nums) {
        if(i==nums.length) {
            res.add(new ArrayList<>(list));
            return;
        }

        list.add(nums[i]);
        backtrack(i+1,list,res,nums);
        list.remove(list.size()-1);
        backtrack(i+1,list,res,nums);
    }
}