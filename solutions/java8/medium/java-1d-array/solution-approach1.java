// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-1d-array/problem?isFullScreen=true
// Problem     Java 1D Array (Part 2)
// Difficulty  Medium
// Subdomain   Data Structures
// Platform    HackerRank
// Language    java8
// Status      Accepted
// Submitted   2026-12-26, 08:00 p.m.
// ──────────────────────────────────────────────────


import java.util.*;

public class Solution {

    public static boolean canWin(int leap, int[] game) {
        return canWin(leap, game, 0);
    }

    public static boolean canWin(int leap, int[] game, int index) {
        if (index >= game.length) {
            return true;
        }

        if (index < 0 || game[index] == 1) {
            return false;
        }

        game[index] = 1;

        return canWin(leap, game, index + leap)
            || canWin(leap, game, index + 1)
            || canWin(leap, game, index - 1);
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int q = scan.nextInt();

        while (q-- > 0) {
            int n = scan.nextInt();
            int leap = scan.nextInt();

            int[] game = new int[n];

            for (int i = 0; i < n; i++) {
                game[i] = scan.nextInt();
            }

            System.out.println(canWin(leap, game) ? "YES" : "NO");
        }

        scan.close();
    }
}
