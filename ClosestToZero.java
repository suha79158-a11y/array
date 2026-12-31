class ClosestToZero {
    public static void main(String[] args) {

        int a[] = {-8, -3, 5, 2, 7};

        int minSum = 99999;
        int x = 0, y = 0;

        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {

                int sum = a[i] + a[j];

                if (Math.abs(sum) < Math.abs(minSum)) {
                    minSum = sum;
                    x = a[i];
                    y = a[j];
                }
            }
        }

        System.out.println("Two Elements: " + x + " and " + y);
        System.out.println("Sum: " + minSum);
    }
}