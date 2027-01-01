class Solution {
    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        // Code here
        
        boolean [] visited=new boolean[adj.size()];
        Queue<int[]>queue=new LinkedList<>();
        for(int i=0;i<adj.size();i++){
            if(!visited[i]){
                visited[i]=true;
                queue.add(new int[]{i,-1});
                while(!queue.isEmpty()){
                    int [] curr=queue.poll();
                    int node=curr[0];
                    int parent=curr[1];
                    for(int neigh:adj.get(node)){
                        if(!visited[neigh]){
                            visited[neigh]=true;
                            queue.add(new int[]{neigh,node});
                        }
                        else if(neigh!=parent){
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}