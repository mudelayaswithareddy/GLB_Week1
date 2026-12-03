import java.util.*;

class MajorityElementII {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> list = new ArrayList<>();

        int a = 0, b = 0;
        int count1 = 0, count2 = 0;

        for (int num : nums) {
            if (count1 > 0 && num == a) {
                count1++;
            }
            else if (count2 > 0 && num == b) {
                count2++;
            }
            else if (count1 == 0) {
                a = num;
                count1 = 1;
            }
            else if (count2 == 0) {
                b = num;
                count2 = 1;
            }
            else {
                count1--;
                count2--;
            }
        }

        count1 = 0;
        count2 = 0;

        for (int num : nums) {
            if (num == a) {
                count1++;
            }
            else if (num == b) {
                count2++;
            }
        }

        if (count1 > nums.length / 3) {
            list.add(a);
        }

        if (count2 > nums.length / 3) {
            list.add(b);
        }

        return list;
    }
}