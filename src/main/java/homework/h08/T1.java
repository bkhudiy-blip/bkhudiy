package homework.h08;

public class T1 {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max = 0;
        int count = 0;

        for (int n : nums) {
            if (n == 1) {
                count++;
            } else {
                count = 0;
            }

            if (count > max) {
                max = count;
            }
        }

        return max;
    }
}

