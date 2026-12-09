class Solution {
    public int numSpecialEquivGroups(String[] words) {
        HashSet<String> set = new HashSet<>();

        for (String s : words) {
            int[] even = new int[26];
            int[] odd = new int[26];

            for (int i = 0; i < s.length(); i++) {
                if (i % 2 == 0) {
                    even[s.charAt(i) - 'a']++;
                } else {
                    odd[s.charAt(i) - 'a']++;
                }
            }

            String key = Arrays.toString(even) + Arrays.toString(odd);
            set.add(key);
        }

        return set.size();
    }
}