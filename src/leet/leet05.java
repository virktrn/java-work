package leet;

public class leet05 {

    public static void main(String[] args) {

        String s = "babad";

        System.out.println(longestPalindrome(s));
    }

    public static String longestPalindrome(String s) {

        String answer = "";

        for (int i = 0; i < s.length(); i++) {

            // Check odd length palindrome
            String odd = checkPalindrome(s, i, i);

            // Check even length palindrome
            String even = checkPalindrome(s, i, i + 1);

            // Update answer
            if (odd.length() > answer.length()) {
                answer = odd;
            }

            if (even.length() > answer.length()) {
                answer = even;
            }
        }

        return answer;
    }

    public static String checkPalindrome(String s, int left, int right) {

        while (left >= 0 &&
                right < s.length() &&
                s.charAt(left) == s.charAt(right)) {

            left--;
            right++;
        }

        // substring ending index is excluded
        return s.substring(left + 1, right);
    }
}