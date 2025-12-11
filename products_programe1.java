class Products {

    public int[] product(int arr[], int n) {
        int[] prod = new int[n];

        int temp = 1;
        for (int i = 0; i < n; i++) {
            prod[i] = temp;
            temp *= arr[i];
        }

        temp = 1;
        for (int i = n - 1; i >= 0; i--) {
            prod[i] *= temp;
            temp *= arr[i];
        }

        return prod;
    }

    // MAIN METHOD TO RUN THE PROGRAM
    public static void main(String[] args) {
        Products p = new Products();

        int arr[] = {1, 2, 4, 6};
        int n = arr.length;

        int result[] = p.product(arr, n);

        System.out.print("Output: ");
        for (int val : result) {
            System.out.print(val + " ");
        }
         // ---------- Test Case 2 ----------
        int arr2[] = {-1, 0, 1, 2, 3};
        int result2[] = p.product(arr2, arr2.length);

        System.out.print("Output 2: ");
        for (int val : result2) {
            System.out.print(val + " ");
        }

        System.out.println();
    }
}
