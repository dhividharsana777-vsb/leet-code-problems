class Solution {
    public int findMin(int[] nums) {
        int size = nums.length;

        int low =0;
        int high =nums.length-1;
        int minimumEl = Integer.MAX_VALUE;

        while(low <=high){
            int middle = low + (high-low)/2;

            boolean isLeftHalfSorted = (nums[low] <= nums[middle]);

            if(isLeftHalfSorted){
                // That means Left_half is sorted But Right_half is not sorted
                int leftHalfMinEl = nums[low];
                minimumEl = Math.min(minimumEl,leftHalfMinEl);

                // Ok now there is no use of left half we can discard it by updating
                // `low = middle +1`  we already check  nums[middle] thats is why `middle+1` index
                low = middle +1;
            }else{
                 // That means Right_half is sorted But Left_half is not sorted
                 int rightHalfMinEl = nums[middle];
                 minimumEl = Math.min(minimumEl,rightHalfMinEl);

                 // Now we have checked the right half and we can discard that port by updating high to `middle-1`
                 // we have already checked the nums[middle] that is why `middle-1` index
                 high = middle-1; 
            }

            
        }
        return minimumEl;
    }
}
