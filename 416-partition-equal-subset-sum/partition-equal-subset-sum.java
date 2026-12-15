class Solution {
    int[][] dp;
    public boolean solve(int[] arr, int target, int idx){
        if(idx==arr.length)return false;
        if(target == 0)return true;
        if(dp[idx][target] != -1)return dp[idx][target] == 1;
        boolean exc = solve(arr, target, idx + 1);
        boolean inc = false;
        if(arr[idx] <= target){
            inc = solve(arr, target - arr[idx], idx + 1);
        }
        dp[idx][target] = (inc || exc) ? 1 : 0;
        return inc || exc;
    }
    public boolean canPartition(int[] nums) {
        int sum = Arrays.stream(nums).sum();
        if(sum % 2 == 1)return false;
        dp = new int[nums.length][sum + 1];
        for(int i = 0;i < nums.length;i++)Arrays.fill(dp[i], -1);
        return solve(nums, sum / 2, 0);
    }
}