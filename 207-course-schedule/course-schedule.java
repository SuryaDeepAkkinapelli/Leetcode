class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        Map<Integer,List<Integer>> mp = new HashMap<>();
        int[] inDegree = new int[numCourses];
        for(int i = 0;i < numCourses;i++){
            mp.put(i,new ArrayList<>());
        }
        for(int[] course : prerequisites){
            mp.get(course[1]).add(course[0]);
            inDegree[course[0]]++;
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i =0 ;i < numCourses;i++){
            if(inDegree[i] == 0){
                q.add(i);
            }
        }
        int cnt = 0;
        while(!q.isEmpty()){
            int ele = q.remove();
            cnt++;
            for(int v : mp.get(ele)){
                inDegree[v]--;
                if(inDegree[v] == 0){
                    q.add(v);
                }
            }
        }
        return cnt == numCourses;
    }
}