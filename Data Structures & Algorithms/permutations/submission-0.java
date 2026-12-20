class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        backtrack(new ArrayList<>(), res, nums);
        return res;
    }

    private void backtrack(List<Integer> list, List<List<Integer>> res, int[] nums) {
        if(list.size() == nums.length) {
            res.add(new ArrayList<>(list));
            return;
        }
        for(int num: nums) {
            if(!list.contains(num)) {
                list.add(num);
                backtrack(list,res,nums);
                list.removeLast();
            }
        }
    }
}