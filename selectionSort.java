public class selectionSort {
    public static void select_sort(int[] nums){
        int min = 0;
        int n = nums.length;
        for(int i = 0; i<n; i++){
            min = i;
            for(int j = i; j<n; j++){
                
                if(nums[j]<nums[min]){
                    min = j;
                }
            }
            int temp = nums[i];
            nums[i] = nums[min];
            nums[min] = temp;
        }

        for(int i = 0; i<n; i++){
            System.out.println(nums[i]);
        }
    }

    public static void main(String [] args){
        int [] nums = {29, 72, 98, 13, 87, 66, 52, 51, 36};
        select_sort(nums);
    }

    
    
}
