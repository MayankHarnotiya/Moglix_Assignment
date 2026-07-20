import java.util.*;

public class LongestValidParentheses {

    public static int longestValidParentheses(String s) {

        int open = 0;
        int close = 0;
        int maxLength = 0;

        // Left to Right
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(')
                open++;
            else
                close++;

            if (open == close)
                maxLength = Math.max(maxLength, 2 * open);
            else if (close > open) {
                open = 0;
                close = 0;
            }
        }

        open = 0;
        close = 0;

        // Right to Left
        for (int i = s.length() - 1; i >= 0; i--) {
            if (s.charAt(i) == '(')
                open++;
            else
                close++;

            if (open == close)
                maxLength = Math.max(maxLength, 2 * open);
            else if (open > close) {
                open = 0;
                close = 0;
            }
        }

        return maxLength;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        System.out.println(longestValidParentheses(s));

        sc.close();
    }
}

/*
Time Complexity: O(n)
- Left to Right traversal: O(n)
- Right to Left traversal: O(n)
- Overall: O(n)

Space Complexity: O(1)
- Uses only three integer variables (open, close, maxLength)
- No extra data structures are used.
*/