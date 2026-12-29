public class largestNumber {
    public static void main(String[]args){
        int a[]={4,1,12,3,6,3};
        System.out.println("The biggest number is :"+check(a));
    }
    public static int check(int a[]){
        int large=Integer.MIN_VALUE;
        for(int i=0;i<a.length;i++){
            if(large<a[i]){
                large=a[i];
            }
        }
        return large;
    }
}

