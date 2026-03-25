public class mergeSort {
    public static void merge_sort(int[] nums, int lb, int ub){
        if(lb<ub){
            int mid = (lb+ub)/2;
            merge_sort(nums, lb, mid);
            merge_sort(nums, mid+1, ub);
            merge(nums, lb, mid, ub);
        }
        
    }

    public static void merge(int[] nums, int lb, int mid, int ub){
        int i = lb;
        int j = mid+1;
        int k = 0;
        int [] temp = new int[ub-lb+1];
        while(i<=mid && j<=ub){
            if(nums[i]<= nums[j]){
                temp[k] = nums[i];
                i++;
            }else{
                temp[k] = nums[j];
                j++;
            }
            k++;
        }

        if(i>mid){
            while(j<=ub){
                temp[k] = nums[j];
                j++;
                k++;
            }
        }else{
            while(i<=mid){
                temp[k] = nums[i];
                i++;
                k++;
            }
        }

        for(int g =0; g<temp.length; g++){
            nums[lb+g] = temp[g];
        }
    }

    public static void main (String [] args){
        int [] nums= {38, 27, 43, 3, 9, 82, 10};
        merge_sort(nums, 0, nums.length-1);
        for(int i =0; i<nums.length; i++){
            System.out.println(nums[i]);
        }
    }
    
}
