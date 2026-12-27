class Solution {
    public int compress(char[] chars) {
        int n = chars.length;
        int read = 0;
        int write = 0;

        while (read < n) {
            char ch = chars[read];
            int count = 0;

            while (read < n && chars[read] == ch) { 
                read++;
                count++;
            }
 
            chars[write++] = ch;

            if (count > 1) {
                String s = String.valueOf(count);   

                for (char c : s.toCharArray()) {
                    chars[write++] = c;
                }
            }
        }

        return write;
    }
}