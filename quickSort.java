public class quickSort {
    public static void quick_sort(int[] nums, int lb, int ub){
        int loc = 0;
        if(lb<ub){
            loc = partition(nums, lb, ub);
            quick_sort(nums, lb, loc-1);
            quick_sort(nums, loc+1, ub);

        }

    }

    public static int partition(int[] nums, int lb, int ub){
        int pivot = nums[lb];
        int start = lb;
        int end = ub;
        while(start < end){
            while(start <= ub && nums[start]<=pivot){
                start++;
            }
            while(end >= lb && nums[end]>pivot){
                end--;
            }
            if(start < end){
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            }

        }
        if(start>end){
            int temp = nums[end];
            nums[end] = nums[lb];
            nums[lb] = temp;

        }
        return end;
    }
    
    public static void main(String[] args) {
        int [] nums = {10, 15, 1, 2, 9, 16, 11};
        quick_sort(nums, 0, nums.length-1);
        for(int i = 0; i<nums.length; i++){
            System.out.println(nums[i]);
        }
    }
}
