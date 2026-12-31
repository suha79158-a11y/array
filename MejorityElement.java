class MajorityElement {
    public static void main(String[] args) {

        int a[] = {10, 10, 10, 20, 30};
        int n = a.length;
        int key = 10;
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (a[i] == key) {
                count++;
            }
        }

        if (count > n / 2) {
            System.out.println("Majority Element: " + key);
        } else {
            System.out.println("Not a Majority Element");
        }
    }
}
