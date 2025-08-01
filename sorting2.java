import java.util.*;

public class sorting2 {
    
   
    // insertion sort by recursion
     public static  int[] nums={2,4,1,6,7,1};
    static int n=nums.length;
    public static int[] insert(int[] nums, int low){
        if(low>nums.length-1){
            return nums;
        }
        if(nums[low]<nums[low-1]){
            int temp=nums[low];
            nums[low]=nums[low-1];
            nums[low-1]=temp;
        }
        insert(nums, low+1);
        return nums;
    }
    public static int[] insertionSort(int[]nums){
        int low=1;
        if(n==0){
            return nums;
        }
        insert(nums,low);
        n--;
        insertionSort(nums);
        // // for(int i=0;i<nums.length;i++){
        // //     System.out.print(nums[i] +" ");
        // // }
        // System.out.println("");       
        return nums;
            
    }
   
    // bubble sort with two recrsion 
    public static int swapNum=0;
    public static int[] bubble(int[] nums,int low){
       
        if(low>nums.length-2){
            return nums;
        }
         swapNum=0;
        if(nums[low]>nums[low+1]){
            int temp=nums[low];
            nums[low]=nums[low+1];
            nums[low+1]=temp;
            swapNum=1;
        }
        bubble(nums, low+1);
        return nums;

    }
    public static int[] bubbleSort2(int[] nums){
             
        bubble(nums,0);
        if(swapNum==0){
            return nums;
        }
        bubbleSort2(nums);
        return nums;
        

    }
    public static void main(String args[]){
        
       
       
       insertionSort(nums);
       for(int i=0;i<nums.length;i++){
        System.out.print(nums[i]+" ");
       }
       System.out.println("");
       bubbleSort2(nums);
       for(int i=0;i<nums.length;i++){
        System.out.print(nums[i]+" ");
       }
       

    }
}
