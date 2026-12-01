import java.util.Scanner;

class BinaryS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a[] = {10, 20, 30, 40, 50};

        System.out.print("Enter the element to search: ");
        int key = sc.nextInt();

        int l = 0;
        int h = a.length - 1;
        int mid;
        int flag = 0;

        while (l <= h) {
            mid = (l + h) / 2;

            if (a[mid] == key) {
                flag = 1;
                break;
            }
            else if (key < a[mid]) {
                h = mid - 1;
            }
            else {
                l = mid + 1;
            }
        }

        if (flag == 1) {
            System.out.println("Element found");
        }
        else {
            System.out.println("Element not found");
        }

        sc.close();
    }
}

