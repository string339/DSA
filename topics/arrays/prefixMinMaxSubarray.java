public class prefixMinMaxSubarray{
    public static void main(String[]args){
        int arr[]={1,-2,6,-1,3};
        check(arr);
    }
    public static void check(int arr[]){
        int prefix[]=new int[arr.length];
        prefix[0]=arr[0];
        for(int i=1;i<prefix.length;i++){
            prefix[i]=prefix[i-1]+arr[i];
        }
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        int sum=0;
        for(int i=0;i<prefix.length;i++){
            sum=0;
            for(int j=i;j<prefix.length;j++){
                sum=i==0?prefix[j]:prefix[j]-prefix[i-1];
                if(sum>max){
                    max=sum;
                }
                if(sum<min){
                    min=sum;
                }
            }
        }
        System.out.println("The max sum of subarray is: "+max);
        System.out.println("The min sum of subarray is: "+min);
    }
}