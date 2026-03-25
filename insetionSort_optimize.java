public class insetionSort_optimize {
    public static void insert_sort_optimize(int[] nums){
        int n = nums.length;
        for( int i = 1; i<n; i++){
            int key = nums[i];
            int j = i -1;
            while(j>=0 && nums[j]>key){
                nums[j+1]=nums[j];
                j--;
            }
            nums[j+1] = key;

        }
        for(int i = 0; i<n; i++){
            System.out.println(nums[i]);
        }
    }

    public static void main(String [] args){
        int [] nums = {85, 12, 59, 45, 72, 51};
        insert_sort_optimize(nums);
    }
    
}
