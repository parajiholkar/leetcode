class Solution {

    public class pair{
        int src;
        int des;

        public pair(int s, int d){
            this.src = s;
            this.des = d;
        }
    }

    public int[] findOrder(int numCourses, int[][] prerequisites) {
        if(prerequisites.length==0){
            int[] result = new int[numCourses];
            for(int i=0; i<numCourses; i++){
                result[i] = i;
            }
            return result;
        }


        ArrayList<pair>[] graph = new ArrayList[numCourses];

        for(int i=0; i<numCourses; i++){
            graph[i] = new ArrayList<>();
        }

        for(int[] edge: prerequisites){
            graph[edge[1]].add(new pair(edge[1], edge[0]));
        }

        boolean[] vis = new boolean[numCourses];
        boolean[] isInStack = new boolean[numCourses];

        Stack<Integer> st = new Stack<>();

        for(int i=0; i<numCourses; i++){
            if(!vis[i]){
                boolean isCycle = iscycle(graph, i, vis, st, isInStack);
                if(isCycle) return new int[0];
            }
        }

        int[] result = new int[numCourses];
        int i=0;
        while(!st.empty()){
            int top = st.pop();
            result[i] = top;
            i++;
        }

        return result;
    }

    public boolean iscycle(ArrayList<pair>[] graph, int curr, boolean[] vis, Stack<Integer> st, boolean[] isInStack){
        vis[curr] = true;
        isInStack[curr] = true;

        for(int i=0; i<graph[curr].size(); i++){
            pair e = graph[curr].get(i);
            if(isInStack[e.des]) return true;

            if(vis[e.des]) continue;

            if(iscycle(graph, e.des, vis, st, isInStack)) return true;
        }

        st.push(curr);
        isInStack[curr] = false;
        return false;
    }
}