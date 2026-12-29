public class MinMaxSubarray {
    public static void main(String[]args){
        int arr[]={1,2,3};
        sub(arr);
    }
    public static void sub(int arr[]){
          int sum=0;
          int tot=0;
          int min=Integer.MAX_VALUE;
          int max=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
                for(int k=i;k<=j;k++){
                    sum=sum+arr[k];
                    
            }
            tot++;
            System.out.print(sum);
            if(sum>max){
                max=sum;
            }
            if(sum<min){
                min=sum;
            }
            System.out.println();
            sum=0;
        }
        System.out.println();
        }
        System.out.println("The total number of subarrays is: "+tot );
        System.out.println("The max sum is: "+max);
        System.out.println("The min sum is: "+min);
    }
}
