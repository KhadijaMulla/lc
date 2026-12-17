class Solution {
    public int splitArray(int[] nums, int k) {
        int start=0;
        int end=0;
        for(int num:nums){
            start=Math.max(start,num);
            end=end+num;
        }
        while(start<end){
             int mid=start+(end-start)/2;
            int sum=0;
            int count=1;
            for(int num:nums){
            if(sum+num>mid){
                count++;
                sum=num;
            }
            else{
                sum=sum+num;
            }
        }
        if(count>k){// count increases when we create more subarrays so we should increase sum
            start=mid+1;
        }
        else{
            end=mid;
        }
        }
    
    return start;
}
}
