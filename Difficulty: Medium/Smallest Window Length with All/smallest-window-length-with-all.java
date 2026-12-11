class Solution {
    public int findSubString(String s) {
        // code here
        //go till the all find and then go to shrink the windoew
        int min=Integer.MAX_VALUE;
        HashSet<Character>set=new HashSet<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            set.add(ch);
        }
        int j=0;
        HashMap<Character,Integer>map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(map.containsKey(ch)){
                map.put(ch,map.get(ch)+1);
            }
            else{
                map.put(ch,1);
            }
                while(map.size()==set.size()){
                    min=Math.min(min,i-j+1);
                    char left=s.charAt(j);
                    map.put(left,map.get(left)-1);
                    if(map.get(left)==0){
                        map.remove(left);
                    }
                    j++;
                }
            
        }
        return min;
        
    }
}