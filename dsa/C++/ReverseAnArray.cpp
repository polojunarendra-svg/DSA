//
// Created by poloj on 17-06-2026.
//
//
//Reverse an array arr[]. Reversing an array means rearranging the elements such that the first element becomes the last, the second element becomes second last and so on.
//
//        Examples:
//
//Input: arr[] = [1, 4, 3, 2, 6, 5]
//Output:  [5, 6, 2, 3, 4, 1]
//Explanation: The first element 1 moves to last position, the second element 4 moves to second-last and so on.
//
//Input: arr[] = [4, 5, 1, 2]
//Output: [2, 1, 5, 4]
//Explanation: The first element 4 moves to last position, the second element 5 moves to second last and so on.
// By Two pointer approach
#include "ReverseAnArray.h"
#include<iostream>
using namespace std;
int main(void) {
    int arr[]={1,4,3,2,6,5};
    int n = sizeof(arr)/sizeof(arr[0]);
    int left=0;
    int right=n-1;
    while(left<right) {
        int temp=arr[left];
        arr[left]=arr[right];
        arr[right]=temp;
        left++;
        right--;
    }
    for(int i=0;i<n;i++) {
        cout<<arr[i]<<" ";
    }
    return 0;
}