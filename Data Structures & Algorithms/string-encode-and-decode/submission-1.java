class Solution {
    private static final char SEPARATOR = '\u0100';
    private static final char ESCAPE = '\\';
    public String encode(List<String> strs) {
        StringBuilder encoded = new StringBuilder();
        for (String string : strs) {
            encoded.append(string.length()).append('#').append(string);
        }
        return encoded.toString();
    }

    public List<String> decode(String str) {
        List<String> strings = new ArrayList<>();
        int index = 0;
        while (index < str.length()) {
            int prefixStart = index;
            int length = 0;
            while (index < str.length() && str.charAt(index) != '#') {
                char character = str.charAt(index);
                if (character < '0' || character > '9') {
                    throw new IllegalArgumentException("Length must contain only digits");
                }
                int digit = character - '0';
                if (length > (Integer.MAX_VALUE - digit) / 10) {
                    throw new IllegalArgumentException("String length exceeds supported range");
                }
                length = length * 10 + digit;
                index++;
            }
            if (index == prefixStart || index == str.length()) {
                throw new IllegalArgumentException("Missing length or '#' delimiter");
            }
            index++;
            if (length > str.length() - index) {
                throw new IllegalArgumentException("Incomplete encoded string");
            }
            strings.add(str.substring(index, index + length));
            index += length;
        }
        return strings;
    }
}
