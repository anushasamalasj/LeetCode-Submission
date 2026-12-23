## 01. Max Sum Subarray of Size K

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/max-sum-subarray-of-size-k5313/1)

### Problem Description

**Task:** Given an array of integers arr[] and a number k. Return the maximum sum of a subarray of size k.Note: A subarray is a contiguous part of any given array.Examples:Input: arr[] = [100, 200, 300, 400], k = 2

#### Examples

##### Example 1

- **Output:**
```text
400
```
- **Explanation:** arr_3 = 400, which is maximum.

### Time and Auxiliary Space Complexity

- **Expected Time Complexity:** O(n)
- **Expected Auxiliary Space Complexity:** O(1)

### Accepted Solutions (2)

#### Solution 1 (Java)

- **Submitted:** 2026-12-23 21:13:35
- **Status:** Correct
- **Marks:** 0

```java
class Solution {
    public int maxSubarraySum(int[] arr, int k) {
        int n = arr.length;
        int maxSum = 0;
        int windowSum = 0;
        for(int i = 0; i< k; i++){
            windowSum += arr[i];
        }
        maxSum = windowSum;
        for(int j = k; j < n; j++){
            windowSum += arr[j];
            windowSum -= arr[j-k];
            maxSum = Math.max(windowSum, maxSum);
        }
        return maxSum;
    }
}
```

#### Solution 2 (Java)

- **Submitted:** 2026-12-23 21:06:15
- **Status:** Correct
- **Marks:** 2

```java
class Solution {
    public int maxSubarraySum(int[] arr, int k) {
        int n = arr.length;
        int maxSum = 0;
        int windowSum = 0;
        for(int i = 0; i< k; i++){
            windowSum += arr[i];
        }
        maxSum = windowSum;
        for(int j = k; j < n; j++){
            windowSum += arr[j];
            windowSum -= arr[j-k];
            maxSum = Math.max(windowSum, maxSum);
        }
        return maxSum;
    }
}
```

*Generated on: 23/12/2026, 21:16:28*