// //
// // Created by poloj on 17-06-2026.
// //
// Given an array of integers arr[], the task is to find the maximum and minimum elements in the array using the minimum number of comparisons.
//
// Examples:
//
// Input: arr[] = [3, 5, 4, 1, 9]
// Output: [1, 9]
// Explanation: The minimum element is 1, and the maximum element is 9.
//
// Input: arr[] = [22, 14, 8, 17, 35, 3]
// Output: [3, 35]
// Explanation: The minimum element is 3, and the maximum element is 35.
#include<stdio.h>
int main(void) {
    int arr[] = {3,5,4,1,9};
  int n = sizeof(arr) / sizeof(arr[0]);     int ans[2];
    int min = arr[0];
    int max = arr[0];
    for (int i =0;i<n;i++) {
        for (int j =0;j<n;j++) {
            if (arr[i]>arr[j]) {
                max=arr[i];
            }
            else if (arr[i]<arr[j]) {
                min=arr[i];
            }
            else {
                continue;
            }
        }
    }

    ans[0] = min;
    ans[1] = max;
    printf("%d %d",ans[0],ans[1]);
    return 0;
}

