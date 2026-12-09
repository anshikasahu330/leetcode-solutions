
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        HashMap<Character, HashSet<Character>> map = new HashMap<>();

        // Store all possible character replacements
        for (char[] m : mappings) {
            map.putIfAbsent(m[0], new HashSet<>());
            map.get(m[0]).add(m[1]);
        }

        // Check every possible starting position
        for (int i = 0; i <= s.length() - sub.length(); i++) {

            boolean match = true;

            for (int j = 0; j < sub.length(); j++) {

                char a = sub.charAt(j);
                char b = s.charAt(i + j);

                if (a != b &&
                    (!map.containsKey(a) || !map.get(a).contains(b))) {
                    match = false;
                    break;
                }
            }

            if (match) {
                return true;
            }
        }

        return false;
    }
}
