public class Kadane_Algorithm {
    public static void main(String[]args){
        int arr[]={1,-2,6,-1,3};
        check(arr);
    }
    public static void check(int arr[]){
        int currsum=0;
        int maxsum=arr[0];
        for(int i=0;i<arr.length;i++){
                if(currsum+arr[i]>0){
                    currsum+=arr[i];
                }
                else{
                    currsum=0;
                }
                if(currsum>maxsum){
                    maxsum=currsum;
                }
                
            
        }
        System.out.println("Maximum subarray sum is: "+maxsum);
        }   
    }

