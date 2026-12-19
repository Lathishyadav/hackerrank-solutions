// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/java-bigdecimal/problem?isFullScreen=true
// Problem     Java BigDecimal
// Difficulty  Medium
// Subdomain   BigNumber
// Platform    HackerRank
// Language    java8
// Status      Accepted
// Submitted   2026-12-19, 05:38 p.m.
// ──────────────────────────────────────────────────


        Arrays.sort(s, 0, n, new Comparator<String>() {
            public int compare(String a, String b) {
                return new BigDecimal(b).compareTo(new BigDecimal(a));
            }
        });

