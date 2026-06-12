//3558. Number of Ways to Assign Edge Weights I
import java.util.*;
class Solution {
        int maxDepth=0;
    public void dfs(int node,int parent,int depth,ArrayList<Integer> adj[])
    {
        maxDepth=Math.max(maxDepth,depth);
        for(int child : adj[node])
        {
            if(child==parent) continue;
            dfs(child,node,depth+1,adj);
        }
    }
    public int assignEdgeWeights(int[][] edges) {
        int n=edges.length+1;
        ArrayList<Integer> adj[]=new ArrayList[n+1];
        for(int i=1;i<=n;i++)
        {
            adj[i]=new ArrayList<>();
        }
        for(int[] edge:edges)
        {
            int u=edge[0];
            int v=edge[1];
            adj[u].add(v);
            adj[v].add(u);
        }
        dfs(1,-1,0,adj);
        
       long MOD = 1_000_000_007L;

long ans = 1;

for(int i = 0; i < maxDepth - 1; i++)
{
    ans = (ans * 2) % MOD;
}

return (int)ans;
    }
}