public class bubbleSort {
    public static void bubble_sort(int[] nums){
        int temp;
        int n = nums.length;
        for(int i=0; i<n-1; i++){
            for(int j=0; j<n-i-1; j++){
                if(nums[j]>nums[j+1]){
                    temp = nums[j];
                    nums[j] = nums[j+1];
                    nums[j+1] = temp; 
                }

            }
            

        }
        for(int i=0; i<nums.length; i++){
            System.out.println(nums[i]);
        }
    }

    public static void main(String [] args){
        int[] nums = {5, 3, 8, 4, 6};
        bubble_sort(nums);
    }

    
}
    
