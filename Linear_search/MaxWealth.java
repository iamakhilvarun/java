package Linear_search;

// Q - https://leetcode.com/problems/richest-customer-wealth/
public class MaxWealth {

    public static void main(String[] args) {
        int[][] acc = {
        {1,5},{7,3},{3,5}
        };

        System.out.println(max(acc));
    }

    static int max(int[][] account) {
        int maxVal = Integer.MIN_VALUE; // set the maxval to min so it checks if the sum is greater than min value
        for (int i = 0; i < account.length; i++) {
            int sum = 0;
            for (int j = 0; j < account[i].length; j++) {
                sum += account[i][j];
            }
            maxVal = Math.max(maxVal, sum);
        }
        return maxVal;
    }
}
