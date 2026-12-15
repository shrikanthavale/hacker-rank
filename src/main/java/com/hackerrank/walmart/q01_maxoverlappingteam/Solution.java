package com.hackerrank.walmart.q01_maxoverlappingteam;

import java.util.Arrays;
import java.util.Random;

/**
 * Q01 – Max Overlapping Team Size. See PROBLEM.md.
 *
 * Key idea: if every pair in a team overlaps, the whole team is working at the
 * latest start time among them. So the answer is the maximum number of shifts
 * covering any single start time.
 *
 * Efficient:   Time O(n log n) (two sorts + linear sweep), Space O(n) (sorted copies)
 * Brute force: Time O(n^2), Space O(1)
 */
public class Solution {

    /** Efficient solution: sort starts and ends separately, then sweep with two pointers. */
    static int maxTeamSize(int[] startTime, int[] endTime) {
        int n = startTime.length;

        // Copy so we don't modify the caller's arrays.
        int[] starts = Arrays.copyOf(startTime, n);
        int[] ends = Arrays.copyOf(endTime, n);
        Arrays.sort(starts);
        Arrays.sort(ends);

        int maxCount = 0;
        int ended = 0; // number of shifts that finished strictly before the current start

        for (int i = 0; i < n; i++) {
            int point = starts[i];

            // Endpoints are inclusive: a shift ending exactly at 'point' is still working.
            while (ended < n && ends[ended] < point) {
                ended++;
            }

            int started = i + 1; // starts[0..i] are all <= point
            maxCount = Math.max(maxCount, started - ended);
        }
        return maxCount;
    }

    /** Brute force (your version, fixed): for each start time, count who is working at that moment. */
    static int maxTeamSizeBruteForce(int[] startTime, int[] endTime) {
        int maxCount = 0;
        for (int point : startTime) {
            int count = 0;
            for (int i = 0; i < startTime.length; i++) {
                if (startTime[i] <= point && endTime[i] >= point) {
                    count++;
                }
            }
            maxCount = Math.max(maxCount, count);
        }
        return maxCount;
    }

    public static void main(String[] args) {
        System.out.println(maxTeamSize(new int[]{1, 2, 3, 8}, new int[]{4, 5, 6, 9})); // expected 3
        System.out.println(maxTeamSize(new int[]{1, 5}, new int[]{5, 6}));             // expected 2
        System.out.println(maxTeamSize(new int[]{1, 3}, new int[]{2, 4}));             // expected 1 (no overlap)
        System.out.println(maxTeamSize(new int[]{2, 2, 2}, new int[]{2, 5, 3}));       // expected 3 (duplicate starts)

        // Random cross-check: efficient vs brute force.
        Random random = new Random(42);
        for (int t = 0; t < 1000; t++) {
            int n = 1 + random.nextInt(30);
            int[] s = new int[n];
            int[] e = new int[n];
            for (int k = 0; k < n; k++) {
                s[k] = 1 + random.nextInt(50);
                e[k] = s[k] + random.nextInt(20);
            }
            if (maxTeamSize(s, e) != maxTeamSizeBruteForce(s, e)) {
                throw new AssertionError("Mismatch: " + Arrays.toString(s) + " " + Arrays.toString(e));
            }
        }
        System.out.println("Random cross-check passed");

        // Performance at the maximum input size (n = 100,000).
        int n = 100_000;
        int[] s = new int[n];
        int[] e = new int[n];
        for (int k = 0; k < n; k++) {
            s[k] = 1 + random.nextInt(1_000_000_000 - 1);
            e[k] = s[k] + random.nextInt(1_000_000_000 - s[k] + 1);
        }
        long begin = System.nanoTime();
        int result = maxTeamSize(s, e);
        System.out.println("n = 100,000 -> " + result + " in " + (System.nanoTime() - begin) / 1_000_000 + " ms");
    }
}
