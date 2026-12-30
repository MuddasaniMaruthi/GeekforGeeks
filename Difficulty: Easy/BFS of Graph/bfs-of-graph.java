class Solution {
    public ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) {
        // code here
        Queue<Integer>queue=new LinkedList<>();
        ArrayList<Integer>bfs=new ArrayList<>();
        queue.add(0);
        boolean [] visited=new boolean[adj.size()];
        visited[0]=true;
        while(!queue.isEmpty()){
            int node=queue.poll();
            bfs.add(node);
            for(int neigh:adj.get(node)){
                if(!visited[neigh]){
                    visited[neigh]=true;
                    queue.add(neigh);
                }
            }
        }
        return bfs;
    }
}