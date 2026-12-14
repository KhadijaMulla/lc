
import java.util.*;

class Solution {
    public int majorityElement(int[] nums) {
       HashMap<Integer,Integer>map=new HashMap<>();
       
      
       for(int num:nums){
        map.put(num,map.getOrDefault(num,0)+1);
       }
       int ans=0;
       for(int key:map.keySet()){
        if(map.get(key)>nums.length/2){
            ans=key;
        }
        
       }
       return ans;

        

       
    }
}
