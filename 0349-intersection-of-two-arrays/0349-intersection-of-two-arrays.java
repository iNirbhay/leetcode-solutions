import java.util.*;

class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        HashSet<Integer> set = new HashSet<>();

        for(int num : nums2) {
            if(Arrays.binarySearch(nums1, num) >= 0) {
                set.add(num);
            }
        }

        int [] result = new int[set.size()];

        int i = 0;
        for (int num : set) {
            result[i++] = num;
        }
        return result;
    }
}