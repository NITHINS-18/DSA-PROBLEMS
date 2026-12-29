class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        dfs(0, candidates, target, new ArrayList<>(), ans);
        return ans;
    }
    void dfs(int i, int[] candidates, int target,
             List<Integer> temp, List<List<Integer>> ans) {
                int n = candidates.length;
        if (target == 0) {
            ans.add(new ArrayList<>(temp));
            return;
        }
        if (target < 0 || i == n) {
            return;
        }
        temp.add(candidates[i]);
        dfs(i, candidates, target - candidates[i], temp, ans);
        temp.remove(temp.size() - 1);
        dfs(i + 1, candidates, target, temp, ans);
    }
}