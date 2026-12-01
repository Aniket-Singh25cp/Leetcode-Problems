class Solution {
    int ans[] = {-1,-1};
    public void firstOcc(int[] arr, int k){
        int i = 0, j = arr.length - 1;
        while(i <= j){
            int m = i + (j - i) / 2;
            if(arr[m] == k){
                ans[0] = m;
                j = m - 1;
            }else if(k > arr[m]){
                i = m + 1;
            }else{
                j = m - 1;
            }
        }
    }
    public void lastOcc(int[] arr, int k){
        int i = 0, j = arr.length - 1;
        while(i <= j){
            int m = i + (j - i) / 2;
            if(arr[m] == k){
                ans[1] = m;
                i = m + 1;
            }else if(k > arr[m]){
                i = m + 1;
            }else{
                j = m - 1;
            }
        } 
    }
    public int[] searchRange(int[] nums, int target) {
        firstOcc(nums, target);
        lastOcc(nums,target);
        return ans;
    }
}