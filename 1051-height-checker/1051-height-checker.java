class Solution {
    public int heightChecker(int[] heights) {
         int[] arr = heights.clone();
        for(int i=0;i<arr.length-1;i++){
            for (int j=0;j<arr.length-i-1;j++){
                if(arr[j]>arr[j + 1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        int count=0;
        for(int i=0;i<heights.length;i++){
            if(heights[i]!=arr[i]){
                count++;
            }
        }
        return count;
    }
}