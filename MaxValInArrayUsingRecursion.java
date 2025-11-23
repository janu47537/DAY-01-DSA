class MaxValInArrayUsingRecursion {

    
    static int findMax(int arr[], int index) {
        if (index == arr.length - 1) {
            return arr[index];   
        }

        int max = findMax(arr, index + 1);   
        return Math.max(arr[index], max);
    }

    public static void main(String[] args) {
        int arr[] = {10, 25, 5, 89, 3}; 

        int maxVal = findMax(arr, 0);
        System.out.println("Maximum value: " + maxVal);
    }
}
