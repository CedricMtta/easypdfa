package com.cedricmtta.easypdfa;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Leetcode {

    class Solution {
        public int[] getConcatenation(int[] nums) {
            int[] ans = new int[nums.length*2];

            System.arraycopy(nums, 0, ans, 0, nums.length);
            System.arraycopy(nums, 0, ans, nums.length, nums.length);
            return ans;
        }
    }

    @Test
    void leetCode (){
        int[] concatenation = new Solution().getConcatenation(new int[]{1, 2, 3});
    }
}
