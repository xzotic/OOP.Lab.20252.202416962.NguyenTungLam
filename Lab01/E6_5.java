import java.util.Arrays;
import java.util.Scanner;

public class E6_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;
        do {
            System.out.print("Nhap so phan tu: ");
            n = sc.nextInt();
        } while (n <= 0);

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Nhap phan tu thu " + (i + 1) + ": ");
            arr[i] = sc.nextInt();
        }

        int sum = 0;
        for (int x : arr) sum += x;

        double avg = (double) sum / n;

        Arrays.sort(arr);

        System.out.println("Mang sau khi sap xep: " + Arrays.toString(arr));
        System.out.println("Tong = " + sum);
        System.out.println("Trung binh = " + avg);

        sc.close();
    }
}