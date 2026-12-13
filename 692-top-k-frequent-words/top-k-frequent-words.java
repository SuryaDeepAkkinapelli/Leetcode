class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        List<String> ans = new ArrayList<>();
        Map<String,Integer> mp = new HashMap<>();
        for(String s : words){
            mp.put(s,mp.getOrDefault(s,0) + 1);
        }
        Arrays.sort(words,(a, b)->{
            int freqA = mp.get(a);
            int freqB = mp.get(b);
            if(freqA != freqB)return freqB - freqA;
            return a.compareTo(b);
        });
        int cnt = 0;
        for(int i = 0;i < words.length && cnt != k;i++){
            if(ans.size() >= 1 && ans.get(ans.size() - 1).equals(words[i])){
                continue;
            }
            cnt++;
            ans.add(words[i]);

        }
        return ans;

    }
}