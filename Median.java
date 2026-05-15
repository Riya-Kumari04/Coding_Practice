import java.util.*;

class Median {
    public double findMedian(int[] arr) {
        Arrays.sort(arr);
        int n = arr.length;

        // Even length
        if(n % 2 == 0) {
            return (arr[n/2] + arr[n/2 - 1]) / 2.0;
        }
        // Odd length
        else {
            return arr[n/2];
        }
    }
}