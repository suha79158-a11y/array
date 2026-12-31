class ArraySwap {
    public static void main(String[] args) {

        int a[] = {10, 20, 30, 40, 50};

        for (int i = 0; i < a.length - 1; i += 2) {
            int temp = a[i];
            a[i] = a[i + 1];
            a[i + 1] = temp;
        }

        System.out.println("Array after swapping:");

        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
    }
}