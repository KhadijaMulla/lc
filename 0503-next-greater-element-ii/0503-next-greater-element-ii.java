import java.util.*;

class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        Arrays.fill(result, -1);

        Stack<Integer> st = new Stack<>(); // stores indices

        for (int i = 0; i < 2 * n; i++) {
            int curr = nums[i % n];

            while (!st.isEmpty() && nums[st.peek()] < curr) {
                result[st.pop()] = curr;
            }

            if (i < n) {
                st.push(i);
            }
        }

        return result;
    }







    
}