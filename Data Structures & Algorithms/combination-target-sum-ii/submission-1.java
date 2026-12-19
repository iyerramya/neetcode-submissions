class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(candidates);
        backtrack(0,new ArrayList<>(),0,res,candidates,target);
        return res;
    }

    private void backtrack(int i, List<Integer> list, int sum, List<List<Integer>> res, int[] candidates, int target) {
        if(i <= candidates.length && sum == target) {
            res.add(new ArrayList<>(list));
            return;
        }
        if(i==candidates.length) {
            return;
        }
        if(sum > target) {
            return;
        }
        for(int j=i; j<candidates.length; j++) {
            if(j>i && candidates[j]==candidates[j-1]) {
                continue;
            }
            list.add(candidates[j]);
            backtrack(j+1,list,sum+candidates[j],res,candidates,target);
            list.remove(list.size()-1);
        }
        
        
    }
}