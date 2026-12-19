package sorting;
public class MergeSort {
    public static void main(String[]args){
        int[] arr={3,2,4,1,3};
        int low=0;
        int high=arr.length-1;
        mergeSort(arr,low,high);
        for(int value:arr){
            System.out.print(value+" ");
        }

    }
    static void mergeSort(int[]arr,int low,int high){
        if(low>=high) return;
        int mid=low+(high-low)/2;
        mergeSort(arr,low,mid);
        mergeSort(arr,mid+1,high);
        merge(arr,low,mid,high);
    }
    static void merge(int[] arr,int low,int mid,int high){
        int left=low;
        int right=mid+1;
        int [] temp= new int [high-low+1];
        int k=0;
        while(left<=mid&&right<=high){
            if(arr[left]<=arr[right]){
                temp[k++]=arr[left++];
            }
            else{
                temp[k++]=arr[right++];
            }
        }
        while(left<=mid){
            temp[k++]=arr[left++];
        }
        while(right<=high){
            temp[k++]=arr[right++];
        }
        for(int i=low;i<=high;i++){
            arr[i]=temp[i-low];
        }

    }
}
