class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        } 

        Map<Character, Integer> hashmapS = new HashMap<>();
        Map<Character, Integer> hashmapT = new HashMap<>();        

        for (int i = 0; i < s.length(); i++) {
            if (hashmapS.containsKey(s.charAt(i)))
                hashmapS.put(s.charAt(i), hashmapS.get(s.charAt(i)) + 1);
            else
                hashmapS.put(s.charAt(i), 1);

            if (hashmapT.containsKey(t.charAt(i)))
                hashmapT.put(t.charAt(i), hashmapT.get(t.charAt(i)) + 1);
            else
                hashmapT.put(t.charAt(i), 1);
        }

        return hashmapS.equals(hashmapT);
    }
}
