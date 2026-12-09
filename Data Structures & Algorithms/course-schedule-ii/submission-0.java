class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();

        for( int i=0; i<numCourses;i++){
            graph.add( new ArrayList<>());
        }

        int[] indegree = new int[numCourses];

        for( int pre[] : prerequisites){
           int course = pre[0];
           int prereq = pre[1];
        
    graph.get(prereq).add(course);
    indegree[course]++;
        }
    Queue<Integer> q= new LinkedList<>();
        for( int i=0; i<numCourses; i++){
            if( indegree[i]==0){
                q.offer(i);
            }
        }
        int[] result = new int[numCourses];
        int index =0;
        while(!q.isEmpty()){
            int current = q.poll();
            result[index++] = current;
        for( int neighbour : graph.get(current)){
            indegree[neighbour]--;

            if( indegree[neighbour]==0){
                q.offer(neighbour);
                }
            }
        }
        if(index != numCourses){
            return new int[0];
        }
        return result;
    }
}
