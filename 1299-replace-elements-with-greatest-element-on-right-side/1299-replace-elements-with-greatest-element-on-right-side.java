class Solution {
    public int[] replaceElements(int[] arr) {
        int largest = Integer.MIN_VALUE;
        for(int i = arr.length - 1; i >= 0; i--){
            if(i == arr.length - 1){
                largest = arr[i];
                arr[i] = -1;
            }
            else{
                int current = arr[i];
                arr[i] = largest;
                largest = Math.max(largest , current);
                
            }
        }
        return arr;
    }
}