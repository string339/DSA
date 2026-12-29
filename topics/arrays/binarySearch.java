public class binarySearch{
    public static void main(String[]args){
        int arr[]={2,4,6,8,10,12,14};
        int key=10;
        System.out.println("The key is present at "+search(arr,key) );
    }
    public static int search(int arr[],int key){
        int start=0;
        int end=arr.length-1;
        while(start<=end){
          int mid=(start+(end-start)/2);
            if(key==arr[mid]){
                return mid;
            }
            else if(key<arr[mid]){
                end=mid-1;
            }
            else{
                start=mid+1;
            }
        }
        return -1;
    }
}