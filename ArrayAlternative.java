class ArrayAlternate {
    public static void main(String[] args) {

        int a[] = {10, 20, 30, 40, 50, 60};

        System.out.println("Alternate Elements:");

        for (int i = 0; i < a.length; i += 2) {
            System.out.print(a[i] + " ");
        }
    }
}