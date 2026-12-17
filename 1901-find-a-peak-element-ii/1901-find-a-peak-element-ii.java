class Solution {
    public int[] findPeakGrid(int[][] mat) {
        int m=mat.length;
        int n=mat[0].length;
        int start=0;
        int end=n-1;
        while(start<=end){
            int mid=start+(end-start)/2;
            int maxrow=0;
            for(int i=0;i<m;i++){
                if(mat[i][mid]>mat[maxrow][mid]){
                    maxrow=i;
                }
            }
            int left;
            if(mid-1>=0){
                left=mat[maxrow][mid-1];
            }
            else {
                left=-1;
            }
            int right;
            if(mid+1<n){
                right=mat[maxrow][mid+1];
            }
            else {
                right=-1;
            }
            if(mat[maxrow][mid]>left&&mat[maxrow][mid]>right){
                return new int[]{maxrow,mid};
            }
            if(left>mat[maxrow][mid]){
                end=mid-1;
            }
            else {
                start=mid+1;
            }

        }
        return new int[]{-1,-1};
    }
}