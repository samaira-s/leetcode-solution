class Solution {
    public int[][] merge(int[][] interval) {
        int n=interval.length;
       Arrays.sort(interval ,(a,b) -> Integer.compare(a[0],b[0]));
            int e=0;
            int red[][]=new int[n][2];
            red[0]=interval[0];
        for(int i=1;i<n;i++){
            if(interval[i][0]<=red[e][1]){
               red[e][1]=Math.max(interval[i][1],red[e][1]);
            }
            else{e++;
            red[e]=interval[i];}
        }
        return Arrays.copyOfRange(red,0,e+1);
    }
        
}