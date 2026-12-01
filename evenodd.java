class EvenOdd {
    public static void main(String[] args) {

        int a[] = {10, 15, 20, 25, 30, 35};

        int e = 0;
        int o = 0;

        for (int i = 0; i < a.length; i++) {

            if (a[i] % 2 == 0) {
                e++;
            }
            else {
                o++;
            }
        }

        System.out.println("Even numbers count: " + e);
        System.out.println("Odd numbers count: " + o);
    }
}

