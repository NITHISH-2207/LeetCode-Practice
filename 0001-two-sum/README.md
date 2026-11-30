# 1. Two Sum

**Difficulty:** Easy | **Topics:** Array, HashMap | **Language:** Java

Given an integer array and a target, find two distinct elements whose sum equals the target and return their indices.

**Approach:** Used a HashMap to store previously visited elements and their indices. For each element, checked whether its complement (`target - nums[i]`) already exists.

**Complexity:** O(n) Time | O(n) Space

**Solution:** [0001-two-sum.java](0001-two-sum.java)
