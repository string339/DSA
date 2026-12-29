public class MinMaxSubarray2{
    public static void main(String[]args){
        int arr[]={1,-2,6,-1,3};
        prefix(arr);
    }
    public static void prefix(int arr[]){
        int sum=0;
        int max=Integer.MIN_VALUE;
        int min=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            sum=0;
            for(int j=i;j<arr.length;j++){
                sum=sum+arr[j];
                  if(sum>max){
                max=sum;}
                if(sum<min){
                    min=sum;
                }
            }
            
        }
        System.out.println("The max subarray sum is: "+max);
        System.out.println("The min subarray sum is: "+min);
    }
}
