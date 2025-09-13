import java.util.*;

public class Main {
    public static void main(String[] args) {
        int[] nums = new int[1000];
        Random random = new Random();
        for (int i = 0; i < nums.length; i++) {
            nums[i] = random.nextInt(10001);
        }
        int min3 = -1, min7 = -1, min21 = -1, minAll = -1;
        int best = -1;
        for (int num : nums) {
            if (min21 != -1) {
                int prod = num * min21;
                if (best == -1 || prod < best) best = prod;
            }
            if (num % 3 == 0 && min7 != -1) {
                int prod = num * min7;
                if (best == -1 || prod < best) best = prod;
            }
            if (num % 7 == 0 && min3 != -1) {
                int prod = num * min3;
                if (best == -1 || prod < best) best = prod;
            }
            if (num % 21 == 0 && minAll != -1) {
                int prod = num * minAll;
                if (best == -1 || prod < best) best = prod;
            }
            if (num % 3 == 0) {
                if (min3 == -1) min3 = num;
                else min3 = Math.min(min3, num);
            }
            if (num % 7 == 0) {
                if (min7 == -1) min7 = num;
                else min7 = Math.min(min7, num);
            }
            if (num % 21 == 0) {
                if (min21 == -1) min21 = num;
                else min21 = Math.min(min21, num);
            }
            if (minAll == -1) minAll = num;
            else minAll = Math.min(minAll, num);
        }
        System.out.println(best);
    }
}
