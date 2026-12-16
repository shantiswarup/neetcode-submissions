class Solution {
    private static final char SEPARATOR = '\u0100';
    private static final char ESCAPE = '\\';
    public String encode(List<String> strs) {
        StringBuilder encoded = new StringBuilder();
        for (String string : strs) {
            for (int i = 0; i < string.length(); i++) {
                char character = string.charAt(i);
                if (character == SEPARATOR || character == ESCAPE) {
                    encoded.append(ESCAPE);
                }
                encoded.append(character);
            }
            encoded.append(SEPARATOR);
        }
        return encoded.toString();
    }

    public List<String> decode(String str) {
        List<String> strings = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean escaped = false;
        for (int i = 0; i < str.length(); i++) {
            char character = str.charAt(i);
            if (escaped) {
                if (character != SEPARATOR && character != ESCAPE) {
                    throw new IllegalArgumentException("Invalid escape sequence");
                }
                current.append(character);
                escaped = false;
            } else if (character == ESCAPE) {
                escaped = true;
            } else if (character == SEPARATOR) {
                strings.add(current.toString());
                current.setLength(0);
            } else {
                current.append(character);
            }
        }
        if (escaped || current.length() != 0) {
            throw new IllegalArgumentException("Incomplete encoded string");
        }
        return strings;
    }
}
