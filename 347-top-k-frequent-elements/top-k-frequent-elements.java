class Pair{
    int data;
    int freq;
    public Pair(int data, int freq){
        this.data = data;
        this.freq = freq;
    }
}
class Solution {

    public int[] topKFrequent(int[] nums, int k) {
        int[] ans = new int[k];
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b)->{
            if(a.data != b.data){
                return b.freq - a.freq;
            }
            return a.freq - b.freq;
        });
        Map<Integer, Integer> mp = new HashMap<>();
        for(int i = 0; i< nums.length;i++){
            mp.put(nums[i],mp.getOrDefault(nums[i],0) + 1);
        }
        for(int key : mp.keySet()){
            pq.add(new Pair(key,mp.get(key)));
        }
        int i =0;
        while(i < k){
            ans[i++] = pq.poll().data;
        }
        return ans;
        
    }
}