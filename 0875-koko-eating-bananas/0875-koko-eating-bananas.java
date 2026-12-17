class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int start=1;
        int end=0;
        //maximum pile
        for(int p:piles){
            if(p>end){
                end=p;
            }
        }
        while(start<=end){
            int mid=start+(end-start)/2;
            long hours=0;
            for(int pile:piles){
                if(pile%mid==0){
                    hours+=(long)pile/mid;
                }
                else{
                    hours+=(long)pile/mid+1;
                }
            }
            if(hours<=h){
                end=mid-1;
            }
            else{
                start=mid+1;
            }
        }
        return start;
    }
}

