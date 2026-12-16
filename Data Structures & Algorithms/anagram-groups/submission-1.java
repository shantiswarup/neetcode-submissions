class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> groups = new HashMap<>();
        for (String word : strs) {
            String key = charFrequencyKey(word);
            groups.computeIfAbsent(key, ignored -> new ArrayList<>()).add(word);
        }
        return new ArrayList<>(groups.values());
    }
    private String  charFrequencyKey(String word) {
        int[] counts = new int[26];
        for (char character : word.toCharArray()) {
            counts[character - 'a']++;
        }
        return Arrays.toString(counts);
    }
}
