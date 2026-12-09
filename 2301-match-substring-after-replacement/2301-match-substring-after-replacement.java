class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        boolean[][] map = new boolean[128][128];

        for (int i = 0; i < mappings.length; i++) {
            map[mappings[i][0]][mappings[i][1]] = true;
        }

        for (int i = 0; i <= s.length() - sub.length(); i++) {

            boolean flag = true;

            for (int j = 0; j < sub.length(); j++) {

                char ch1 = s.charAt(i + j);
                char ch2 = sub.charAt(j);

                if (ch1 == ch2) {
                    continue;
                }

                if (!map[ch2][ch1]) {
                    flag = false;
                    break;
                }
            }

            if (flag) return true;
        }

        return false;
    }
}
