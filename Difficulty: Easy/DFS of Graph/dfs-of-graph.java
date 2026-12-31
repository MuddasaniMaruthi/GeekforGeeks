class Solution {
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        // code here
        ArrayList<Integer>list=new ArrayList<>();
        boolean [] visited=new boolean[adj.size()];
        visited[0]=true;
        dfs(0,visited,list,adj);
        return list;
    }
    static void dfs(int node,boolean [] visited,ArrayList<Integer>list,
    ArrayList<ArrayList<Integer>> adj){
       list.add(node);
       for(int neigh:adj.get(node)){
           if(!visited[neigh]){
               visited[neigh]=true;
               dfs(neigh,visited,list,adj);
           }
       }
    }
}
