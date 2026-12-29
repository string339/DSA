class BubbleSortTrace{
    public static void main(String[] args) {
        int[] arr ={5, 3, 8, 1, 2};
        int temp;
    for(int i=0;i<arr.length;i++){
        for(int j=0;j<arr.length-1-i;j++){
            if(arr[j]>arr[j+1]){
                temp=arr[j];
                arr[j]=arr[j+1];
                arr[j+1]=temp;
                System.out.print("array condition: ");
                for(int k=0;k<arr.length;k++){
                System.out.print(arr[k]+" ");
                }
                   System.out.println();
            }
        }
    }
    }
}