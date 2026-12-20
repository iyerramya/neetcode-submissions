class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        HashMap<Integer, Integer> counter = new HashMap<>();
        for (int num : nums) {
            if (!counter.containsKey(num)) counter.put(num, 0);
            counter.put(num, counter.get(num) + 1);
        }
        List<List<Integer>> res = new ArrayList<>();
        backtrack(new ArrayList<>(), res, nums,counter);
        return res;
    }

    private void backtrack(List<Integer> list, List<List<Integer>> res, int[] nums, HashMap<Integer, Integer> counter) {
        if(list.size() == nums.length) {
            res.add(new ArrayList<>(list));
            return;
        }
        
        for (Map.Entry<Integer, Integer> entry : counter.entrySet()) {
            Integer num = entry.getKey();
            Integer count = entry.getValue();
            if (count == 0) continue;
            list.add(num);
            counter.put(num, count - 1);
            backtrack(list,res,nums,counter);
            list.removeLast();
            counter.put(num,count);
        }
    }
}