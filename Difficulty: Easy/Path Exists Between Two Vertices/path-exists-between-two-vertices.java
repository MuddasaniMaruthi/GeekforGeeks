class Solution {
    public boolean checkPath(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        // code here
        boolean [] visited=new boolean[adj.size()];
        visited[u]=true;
        Queue<Integer>queue=new LinkedList<>();
        queue.add(u);
        while(!queue.isEmpty()){
            int node=queue.poll();
            if(node==v){
                return true;
            }
            for(int neigh:adj.get(node)){
                if(!visited[neigh]){
                    visited[neigh]=true;
                    queue.add(neigh);
                }
            }
        }
        return false;
    }
}