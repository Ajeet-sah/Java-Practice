package arrays;

import utils.FastInput;
import utils.Utility;

/**
 * Sample problem: find two indices whose values add up to a target.
 * This class follows the one-problem-per-class approach.
 */
public class TwoSumProblem {
    public void solve() {
        FastInput input = new FastInput();

        int n = input.nextInt();
        int[] numbers = new int[n];
        for (int index = 0; index < n; index++) {
            numbers[index] = input.nextInt();
        }
        int target = input.nextInt();

        int[] result = twoSum(numbers, target);
        Utility.printArray(result);
    }

    private int[] twoSum(int[] numbers, int target) {
        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] + numbers[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1, -1};
    }
}
