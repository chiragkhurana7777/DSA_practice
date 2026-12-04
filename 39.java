class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        solve(0,candidates,target,new ArrayList<>());
        return ans;
    }
    private void solve(int index,int[] arr , int target,List<Integer> ds){
        if(index==arr.length){
            if(target==0){
                ans.add(new ArrayList<>(ds));
            }
            return;
        }

        if(arr[index]<=target){
            ds.add(arr[index]);
            solve(index,arr,target-arr[index],ds);
            ds.remove(ds.size()-1);
        }
        solve(index+1,arr,target,ds);
    }
}