# // Given an array of integers arr[], the task is to find the maximum and minimum elements in the array using the minimum number of comparisons.
# //
# // Examples:
# //
# // Input: arr[] = [3, 5, 4, 1, 9]
# // Output: [1, 9]
# // Explanation: The minimum element is 1, and the maximum element is 9.
# //
# // Input: arr[] = [22, 14, 8, 17, 35, 3]
# // Output: [3, 35]
# // Explanation: The minimum element is 3, and the maximum element is 35.
arr = [3, 5, 4, 1, 9]

n = 0
for item in arr:
    n = n + 1

ans = [0, 0]
min_val = arr[0]
max_val = arr[0]

for i in range(0, n):
    if arr[i] < min_val:
        min_val = arr[i]
    if arr[i] > max_val:
        max_val = arr[i]

ans[0] = min_val
ans[1] = max_val

print(ans[0], ans[1])

