package Gocomet;
import java.util.*;

public class Lexicographicalnumbers {

    static void generate(int num, int n) {

        if (num > n) {
            return;
        }

        System.out.print(num + " ");

        for (int i = 0; i <= 9; i++) {

            int next = num * 10 + i;

            if (next <= n) {
                generate(next, n);
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = 1; i <= 9; i++) {

            if (i <= n) {
                generate(i, n);
            }
        }

        sc.close();
    }
}