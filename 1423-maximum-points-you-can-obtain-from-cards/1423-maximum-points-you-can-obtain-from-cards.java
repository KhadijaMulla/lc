class Solution {
    public int maxScore(int[] cardPoints, int k) {
        
        int score = 0;
        int max = 0;

        for(int i = 0; i < k; i++) {
            score += cardPoints[i];
        }

        max = score;

        for(int i = k - 1, j = cardPoints.length - 1; i >= 0; i--, j--) {
            score -= cardPoints[i];
            score += cardPoints[j];

            max = Math.max(max, score);
        }

        return max;
    }















}

