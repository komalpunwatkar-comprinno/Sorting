public class insertionSort {
    public static void insert_sort(int[] nums){
        int n = nums.length;
        int temp = 0;
        for(int i=0; i<n-1; i++){
            
            for(int j = i+1 ; j>0; j--){
                if(nums[j]<nums[j-1]){
                    temp = nums[j];
                    nums[j]= nums[j-1];
                    nums[j - 1] = temp;
                }
            }
        }

        for(int i =0; i<n; i++){
            System.out.println(nums[i]);
        }
    }

    public static void main(String [] args){
        int[] nums = {85, 12, 59, 45, 72, 51};
        insert_sort(nums);
    }
    
    
}
