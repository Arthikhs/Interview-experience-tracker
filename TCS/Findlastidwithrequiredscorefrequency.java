package TCS;

import java.util.*;

public class Findlastidwithrequiredscorefrequency {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] studentId = new int[n];
        int[] score = new int[n];

        // Read Student ID and Score
        for (int i = 0; i < n; i++) {
            studentId[i] = sc.nextInt();
            score[i] = sc.nextInt();
        }

        int x = sc.nextInt();
        int k = sc.nextInt();

        int count = 0;
        int lastStudentId = -1;

        // Find frequency and last Student ID
        for (int i = 0; i < n; i++) {

            if (score[i] == x) {
                count++;
                lastStudentId = studentId[i];
            }
        }

        // Check required frequency
        if (count >= k) {
            System.out.println(lastStudentId);
        } else {
            System.out.println(-1);
        }

        sc.close();
    }
}