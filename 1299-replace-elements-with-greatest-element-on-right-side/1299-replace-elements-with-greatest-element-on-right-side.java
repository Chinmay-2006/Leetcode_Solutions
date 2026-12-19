class Solution {
    public int[] replaceElements(int[] arr) {
        if(arr.length == 1){
            arr[0] = -1;
            return arr;
        }
        for(int i = 0; i < arr.length; i++){
            if(i == arr.length - 1){
                arr[i] = -1;
                break;
            }
            int largest = Integer.MIN_VALUE;
            for(int j = arr.length - 1; j > i; j--){
                if(largest < arr[j]){
                    largest = arr[j];
                }
            }
            arr[i] = largest;
        }
        return arr;
    }
}