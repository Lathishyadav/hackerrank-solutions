// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-2d-array/problem?isFullScreen=true
// Problem     Java 2D Array
// Difficulty  Easy
// Subdomain   Data Structures
// Platform    HackerRank
// Language    java8
// Status      Accepted
// Submitted   2026-12-23, 06:40 p.m.
// ──────────────────────────────────────────────────


import java.io.*;
import java.util.*;
import java.util.stream.*;
import static java.util.stream.Collectors.toList;

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader =
            new BufferedReader(new InputStreamReader(System.in));

        List<List<Integer>> arr = new ArrayList<>();

        for (int i = 0; i < 6; i++) {
            arr.add(
                Stream.of(bufferedReader.readLine().trim().split("\\s+"))
                    .map(Integer::parseInt)
                    .collect(toList())
            );
        }

        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                int sum = arr.get(i).get(j)
                        + arr.get(i).get(j + 1)
                        + arr.get(i).get(j + 2)
                        + arr.get(i + 1).get(j + 1)
                        + arr.get(i + 2).get(j)
                        + arr.get(i + 2).get(j + 1)
                        + arr.get(i + 2).get(j + 2);

                maxSum = Math.max(maxSum, sum);
            }
        }

        System.out.println(maxSum);
        bufferedReader.close();
    }
}
