class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        backtrack(0,new ArrayList<>(), res, nums);
        return res;
    }

    private void backtrack(int i, List<Integer> list, List<List<Integer>> res, int[] nums) {
        res.add(new ArrayList<>(list));

        if(list.size() == nums.length) {
            return;
        }

        for(int j=i; j<nums.length; j++) {
            if(j>i && nums[j]==nums[j-1]) {
                continue;
            }
            list.add(nums[j]);
            backtrack(j+1,list,res,nums);
            list.removeLast();
        }
    }
}