class Solution {
    public int[] sumZero(int n) {
        int arr[] = new int[n];

        for(int i = 0; i < n/2; i++) {
            arr[2 * i] = i + 1;
            arr[2 * i + 1] = -(i +1);
        }

        return arr;
    }
}