class ReverseArray {
    public static void main(String[] args) {

        int a[] = {10, 20, 30, 40, 50};

        int b = 0;
        int c = a.length - 1;

        while (b < c) {

            int temp = a[b];
            a[b] = a[c];
            a[c] = temp;

            b++;
            c--;
        }

        System.out.println("Reversed Array:");

        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
    }
}

