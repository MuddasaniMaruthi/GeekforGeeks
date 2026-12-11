class Solution {
    public int maxOnes(int arr[], int k) {
        // code here
        
        
        int max=Integer.MIN_VALUE;
        int j=0;
        int zc=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==0){
                zc++;
            }
            while(zc>k){
                if(arr[j]==0){
                    zc--;
                }
                 j++;
            }
            if(zc<=k){
                max=Math.max(max,i-j+1);
            }
        }
        return max;
    }
}