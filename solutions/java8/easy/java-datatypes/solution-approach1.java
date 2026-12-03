// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-datatypes/problem?isFullScreen=true
// Problem     Java Datatypes
// Difficulty  Easy
// Subdomain   Introduction
// Platform    HackerRank
// Language    java8
// Status      Accepted
// Submitted   2026-12-03, 06:19 p.m.
// ──────────────────────────────────────────────────


import java.util.*;
import java.math.BigInteger;

class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        for (int i = 0; i < t; i++) {
            BigInteger x = sc.nextBigInteger();

            if (x.compareTo(BigInteger.valueOf(Long.MIN_VALUE)) < 0 ||
                x.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0) {

                System.out.println(x + " can't be fitted anywhere.");

            } else {
                System.out.println(x + " can be fitted in:");

                if (x.compareTo(BigInteger.valueOf(Byte.MIN_VALUE)) >= 0 &&
                    x.compareTo(BigInteger.valueOf(Byte.MAX_VALUE)) <= 0) {
                    System.out.println("* byte");
                }

                if (x.compareTo(BigInteger.valueOf(Short.MIN_VALUE)) >= 0 &&
                    x.compareTo(BigInteger.valueOf(Short.MAX_VALUE)) <= 0) {
                    System.out.println("* short");
                }

                if (x.compareTo(BigInteger.valueOf(Integer.MIN_VALUE)) >= 0 &&
                    x.compareTo(BigInteger.valueOf(Integer.MAX_VALUE)) <= 0) {
                    System.out.println("* int");
                }

                System.out.println("* long");
            }
        }

        sc.close();
    }
}
