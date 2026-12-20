package sorting;

public class OuickSort {
    public static void main(String[] args){
        int[]arr={4,6,2,5,7,9,1,3};
        quickSort(arr,0,arr.length-1);
        for(int value:arr){
            System.out.print(value+" ");
        }
    }
    static void quickSort(int[] arr,int low , int high){
        if(low<high){
            int parIndex=partition(arr,low,high);
            quickSort(arr,low,parIndex-1);
            quickSort(arr,parIndex+1,high);
        }
    }
    static int partition(int[]arr,int low,int high){
        int pivot=arr[low];
        int i=low;
        int j=high;
        while(i<j){
            while(arr[i]<=pivot && i<high){
                i++;
            }
            while(arr[j]>pivot && j>low){
                j--;
            }
            if(i<j){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }
        }
        int t=arr[low];
        arr[low]=arr[j];
        arr[j]=t;
        return j;
    }

}
