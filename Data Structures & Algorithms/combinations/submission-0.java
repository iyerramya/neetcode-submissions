class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> res = new ArrayList<>();
        backtrack(1,new ArrayList<>(), res, n,k);
        return res;
    }

    private void backtrack(int i, List<Integer> list, List<List<Integer>> res, int n, int k) {
        if(list.size() == k) {
            res.add(new ArrayList<>(list));
            return;
        }
        for(int j=i; j<=n; j++) {
            list.add(j);
            backtrack(j+1,list,res,n,k);
            list.removeLast();
        }
    }
}