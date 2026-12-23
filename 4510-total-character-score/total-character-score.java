class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        Map<Character, Integer> map = new HashMap<>();
        
        for(char ch : word.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int score = 0;

        for(int i=0; i<chars.length(); i++) {
            char ch = chars.charAt(i);

            if(map.containsKey(ch)) {
                int freq = map.get(ch);
                
                if(freq >= limits[i]) {
                    score += limits[i];
                } else {
                    score += freq;
                }
            }
        }

        return score;
    }
} 