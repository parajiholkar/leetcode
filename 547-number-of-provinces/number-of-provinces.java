class Solution {
    public int findCircleNum(int[][] isConnected) {

        boolean[] vis = new boolean[isConnected.length];
        int result = 0;

        for(int i=0; i<isConnected.length; i++){
            if(!vis[i]){
                result++;
                dfs(isConnected, i, vis);
            }
        }

        return result;
        
    }

    public void dfs(int[][] graph, int curr, boolean[] vis){
        vis[curr] = true;

        int[] nodes = graph[curr];

        for(int i=0; i< nodes.length; i++){
            if(nodes[i] == 0) continue;

            if(!vis[i]){
                dfs(graph, i, vis);
            }
        }
    }
}