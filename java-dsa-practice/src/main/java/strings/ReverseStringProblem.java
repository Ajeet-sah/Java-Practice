package strings;

import utils.FastInput;

/**
 * Sample problem: reverse a string using a simple loop.
 */
public class ReverseStringProblem {
    public void solve() {
        FastInput input = new FastInput();
        String text = input.nextLine();
        System.out.println(reverse(text));
    }

    private String reverse(String text) {
        StringBuilder builder = new StringBuilder();
        for (int index = text.length() - 1; index >= 0; index--) {
            builder.append(text.charAt(index));
        }
        return builder.toString();
    }
}
