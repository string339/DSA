import java.util.Scanner;
public class trappingRainwater {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int n=sc.nextInt();
        int[] arr=new int[n];
        for (int i=0;i<n;i++){
            System.out.println("Enter the "+(i+1)+" term:");
            arr[i]=sc.nextInt();
        }
        trap(arr);
    }
    public static void trap(int arr[]){
        int n=arr.length;
        int[] leftMax=new int[n];
        int[] rightMax=new int[n];
        leftMax[0]=arr[0]; 
        for(int i=1;i<n;i++){
          leftMax[i]=Math.max(leftMax[i-1],arr[i]);
        }
        rightMax[n-1]=arr[n-1];
        for(int i=n-2;i>=0;i--){
           rightMax[i]=Math.max(rightMax[i+1],arr[i]); 
        }
        int total=0;
        for (int i=1;i<n-1;i++){
            total+=Math.min(leftMax[i],rightMax[i])-arr[i];
        }
        System.out.println("Total water trapped:"+total);
    }
    }

