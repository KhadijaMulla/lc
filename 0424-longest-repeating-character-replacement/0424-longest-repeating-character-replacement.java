class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();

        int left = 0;
        int max = 0;
        int maxFrequency = 0;

        for(int right = 0; right < s.length(); right++) {

            map.put(s.charAt(right), map.getOrDefault(s.charAt(right), 0) + 1);

            maxFrequency = Math.max(maxFrequency, map.get(s.charAt(right)));

            while((right - left + 1) - maxFrequency > k) {
                map.put(s.charAt(left), map.get(s.charAt(left)) - 1);

                if(map.get(s.charAt(left)) == 0) {
                    map.remove(s.charAt(left));
                }

                left++;
            }

            max = Math.max(max, right - left + 1);
        }

        return max;
    
    
    
    }
}