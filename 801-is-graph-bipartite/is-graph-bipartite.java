class Solution {
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] color = new int[n];
        Arrays.fill(color,-1);
        for(int i = 0;i < n ;i++){
            if(color[i] == -1){
                color[i] = 0;
                if(dfs(i,graph,color) == false){
                return false;
                }
            }
            
        }return true;
    }
    public boolean dfs(int node,int[][] graph,int[] color){
        for(int neighbor : graph[node]){
            if(color[neighbor] == -1){
                color[neighbor] = 1 - color[node];
                if(dfs(neighbor,graph,color) == false){
                return false;
                }
            }else if(color[neighbor] == color[node]){
                return false;
            }
        }
        return true;
    }
    
}