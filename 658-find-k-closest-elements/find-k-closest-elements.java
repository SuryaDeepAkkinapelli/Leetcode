class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b)->{
            int diffA = Math.abs(a - x);
            int diffB = Math.abs(b - x);
            if(diffA == diffB)return a- b;
            return diffA - diffB;
        });
        List<Integer> ans = new ArrayList<>();
        for(int i : arr){
            pq.add(i);
        }
        for(int i = 0;i < k;i++){
            ans.add(pq.poll());
        }
        Collections.sort(ans);
        return ans;
    }
}