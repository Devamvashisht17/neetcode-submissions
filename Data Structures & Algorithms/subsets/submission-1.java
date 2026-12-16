class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans= new ArrayList<>();
        List<Integer> ds= new ArrayList<>();
        helper(0, nums, ans, ds);
        return ans;
    }
    public void helper(int ind, int nums[], List<List<Integer>> ans, List<Integer> ds){
    if(ind ==  nums.length){
        ans.add(new ArrayList<>(ds));
        return;
    }
    ds.add(nums[ind]);
    helper(ind+1, nums, ans, ds);
    ds.remove(ds.size()-1);
    helper(ind+1, nums, ans, ds);
}
}
