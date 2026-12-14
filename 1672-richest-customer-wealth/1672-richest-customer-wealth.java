class Solution {
    public int maximumWealth(int[][] accounts) {
       int s= accounts.length;
       int max=Integer.MIN_VALUE;
       for(int i=0;i<s;i++){
        int val=0;
        for(int j=0;j<accounts[i].length;j++){
            val+=accounts[i][j];
            
        }
        max=Math.max(max,val);
       }
            
        return max;
    }
}
