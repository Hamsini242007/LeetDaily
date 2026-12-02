class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        back(0,nums,new ArrayList<>(),ans);
        return ans;
    }
    public void back(int index, int[] nums, List<Integer> curr, List<List<Integer>> ans){
        ans.add(new ArrayList<>(curr));
        for(int i=index;i<nums.length;i++){
            curr.add(nums[i]);
            back(i+1,nums,curr,ans);
            curr.remove(curr.size()-1);
        }
    }
}