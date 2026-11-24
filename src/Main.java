public class Main {
    public static void quickSort(String[] arr, int start, int end){
        if(start>=end-1){
            return;
        }
        int pivotIndex = end-1;
        String pivot = arr[pivotIndex];
        int numLessThanPivot=start;
        for(int i = start; i<pivotIndex; i++){
            if(arr[i].compareTo(pivot)<0){
                String temp = arr[i];
                arr[i]=arr[numLessThanPivot];
                arr[numLessThanPivot] = temp;
                numLessThanPivot++;
            }
        }
        arr[pivotIndex]=arr[numLessThanPivot];
        arr[numLessThanPivot] = pivot;
        quickSort(arr, 0, numLessThanPivot);
        quickSort(arr,numLessThanPivot+1, end);
    }

    public static void main(String[] args) {
        String[] arr = {"a", "bc", "a", "freedom", "bb", "acb", "bac", "abc", "free", "a"};
        quickSort(arr, 0, arr.length);
        for (String s: arr){
            System.out.println(s);
        }
    }
}