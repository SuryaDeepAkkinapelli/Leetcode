class Solution {
    public long maxProduct(int[] arr) {
        Arrays.sort(arr);
        int n = arr.length;
        long first = Math.abs((long)arr[0] * arr[1]);
        long last = Math.abs((long)arr[n - 1] * arr[n - 2]);
        long both = Math.abs((long)arr[n - 1] * arr[0]);
        
        return Math.max(Math.max(first, last),both) * (long)(1e5);


    }
}