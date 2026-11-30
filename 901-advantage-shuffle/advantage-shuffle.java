class Solution {
    public int[] advantageCount(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        int n = nums1.length;

        int[] ans = new int[nums1.length];
        Integer[] indices = new Integer[n];

        for(int i = 0; i < n; i++){
            indices[i] = i;
        }
        Arrays.sort(indices, (a, b) -> nums2[a] - nums2[b]);
        int left = 0; int right = n-1;
        for(int i = 0; i < n; i++){
            if(nums1[i] > nums2[indices[left]]){
                ans[indices[left]] = nums1[i];
                left++;
            }else{
                ans[indices[right]] = nums1[i];
                right--;
            }
        }
        return ans;
    }
}