class Solution {
    public char nextGreatestLetter(char[] letters, char target) {

        int c = Integer.MAX_VALUE;
        char k = letters[0];

        for (int i = 0; i < letters.length; i++) {

            int a = letters[i] - target;

            if (a > 0 && a < c) {
                c = a;
                k = letters[i];
            }
        }

        return k;
    }
}