// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-primality-test/problem?isFullScreen=true
// Problem     Java Primality Test
// Difficulty  Easy
// Subdomain   BigNumber
// Platform    HackerRank
// Language    java8
// Status      Accepted
// Submitted   2026-12-20, 05:32 p.m.
// ──────────────────────────────────────────────────

import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;



public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        String n = bufferedReader.readLine();
        BigInteger number = new BigInteger(n);

        if (number.isProbablePrime(10)) {
            System.out.println("prime");
        } else {
            System.out.println("not prime");
        }

        bufferedReader.close();
    }
}
