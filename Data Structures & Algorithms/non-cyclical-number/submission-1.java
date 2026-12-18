class Solution {
    public boolean isHappy(int n) {
        Set<Integer> seen = new HashSet<>();

        int[] digits = numToDigitArray(n);
        int result = -1;

        while (!seen.contains(result) && result != 1) {
            seen.add(result);
            result = getSumOfSquares(digits);
            digits = numToDigitArray(result);
        }

        return result == 1;
    }

    private int getSumOfSquares(int[] nums) {
        int sum = 0;
        for (int i=0; i < nums.length; i++) {
            sum += nums[i] * nums[i];
        }
        return sum;
    }

    private int[] numToDigitArray(int n) {
        String digits = new String(n + "");
        char[] digitsChars = digits.toCharArray();
        int[] intDigits = new int[digitsChars.length];
        for (int i=0; i < intDigits.length; i++) {
            intDigits[i] = digitsChars[i] - '0';
        }
        return intDigits;
    }
}
