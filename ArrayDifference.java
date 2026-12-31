class ArrayDifference {
    public static void main(String[] args) {

        int a[] = {10, 50, 30, 20, 40};

        int largest = a[0];
        int smallest = a[0];

        for (int i = 0; i < a.length; i++) {

            if (a[i] > largest) {
                largest = a[i];
            }

            if (a[i] < smallest) {
                smallest = a[i];
            }
        }

        int difference = largest - smallest;

        System.out.println("Largest Element: " + largest);
        System.out.println("Smallest Element: " + smallest);
        System.out.println("Difference: " + difference);
    }
}