# 🧠 Dynamic Programming — Java Solutions

A comprehensive collection of my **Dynamic Programming** solutions in **Java**, tracking my progress through **Striver's A2Z DSA Sheet** and my **288+ solved LeetCode problems**. Every solution demonstrates step-by-step optimization from recursion and memoization to space-optimized bottom-up tabulation.

* **LeetCode Profile:** [https://leetcode.com](https://leetcode.com)
* **Primary Language:** Java
* **Overall LeetCode Progress:** 288+ Problems Solved

---

## 📊 Module Completion Tracker (Striver's A2Z DP Sheet)

| Module | Completed | Status | Core Concepts |
| :--- | :---: | :---: | :--- |
| **Introduction & 1D DP** | **6 / 6** | ✅ Completed | Linear recurrence, state transitions, space optimization |
| **2D / Grid & Matrix DP** | **7 / 7** | ✅ Completed | 2D/3D states, obstacles, variable start/end paths |
| **DP on Stocks** | **6 / 6** | ✅ Completed | State machines (Buy/Sell/Cooldown), transaction limits, fees |
| **DP on Subsequences** | **11 / 11** | ✅ Completed | Take/Not-Take patterns, Target Sum, Knapsack variants |
| **DP on Strings** | **10 / 11** | 🔄 Near Complete | LCS, LPS, Edit Distance, Wildcard Matching, Word Break |
| **Longest Increasing Subsequence (LIS)** | **0 / 6** | ⏳ Next Up | Binary search O(n log n) optimization, printing LIS |
| **Partition / MCM DP** | **0 / 6** | ⏳ Upcoming | Interval DP, Matrix Chain Multiplication, Burst Balloons |

---

## 📝 Solved Problems & Complexity Analysis

### 1. 1D & 2D Introduction DP (7 / 7 Completed)

| Problem | Difficulty | Pattern | Time | Space |
| :--- | :--- | :--- | :--- | :--- |
| Climbing Stairs | Easy | 1D Space-Optimized DP | O(n) | O(1) |
| Frog Jump | Easy | 1D Energy Minimization DP | O(n) | O(1) |
| Frog Jump with K Distances | Medium | K-Step Transition DP | O(n * k) | O(n) |
| Maximum Sum of Non-Adjacent Elements | Medium | Pick / Non-Pick 1D DP | O(n) | O(1) |
| House Robber II | Medium | Circular Array 1D DP | O(n) | O(1) |
| Ninja's Training | Medium | 2D State Restriction DP | O(n * 4 * 3) | O(1) |

### 2. DP on Grids & Matrices (6 / 6 Completed)

| Problem | Difficulty | Pattern | Time | Space |
| :--- | :--- | :--- | :--- | :--- |
| Grid Unique Paths | Medium | 2D Grid Tabulation | O(m * n) | O(n) |
| Unique Paths II | Medium | Obstacle Grid DP | O(m * n) | O(n) |
| Minimum Falling Path Sum | Medium | Variable Start & End Grid DP | O(n^2) | O(n) |
| Triangle | Medium | Fixed Start, Variable End Grid DP | O(n^2) | O(n) |
| Cherry Pickup II | Hard | 3D Dual-Agent Grid DP | O(r * c^2) | O(c^2) |
| Count Square Submatrices with All Ones | Medium | Matrix Square Tabulation | O(m * n) | O(m * n) |

### 3. DP on Stocks (6 / 6 Completed)

| Problem | Difficulty | Pattern | Time | Space |
| :--- | :--- | :--- | :--- | :--- |
| Best Time to Buy and Sell Stock | Easy | Single Transaction Tracking | O(n) | O(1) |
| Best Time to Buy and Sell Stock II | Medium | Unlimited Transactions State DP | O(n) | O(1) |
| Best Time to Buy and Sell Stock III | Hard | At Most 2 Transactions (3D -> 1D) | O(n) | O(1) |
| Best Time to Buy and Sell Stock IV | Hard | At Most K Transactions State DP | O(n * k) | O(k) |
| Best Time to Buy and Sell Stock with Transaction Fee | Medium | State DP with Fee Deduction | O(n) | O(1) |
| Best Time to Buy and Sell Stock with Cooldown | Medium | State Machine with Cooldown Skip | O(n) | O(1) |

### 4. DP on Subsequences (11 / 11 Completed)
* Mastered all 11 standard subsequence and knapsack patterns including Subset Sum Equal to Target, Partition Equal Subset Sum, Count Subsets with Sum K, 0/1 Knapsack, Coin Change I & II, Target Sum, Unbounded Knapsack, and Rod Cutting.

### 5. DP on Strings (10 / 11 Completed)

| Problem | Difficulty | Pattern | Time | Space |
| :--- | :--- | :--- | :--- | :--- |
| Longest Common Subsequence (LCS) | Medium | Dual-Index String DP | O(n * m) | O(m) |
| Longest Common Substring | Medium | Contiguous Match Tabulation | O(n * m) | O(m) |
| Longest Palindromic Subsequence | Medium | Reverse-String LCS | O(n^2) | O(n) |
| Minimum Insertions to Make String Palindrome | Hard | N - LPS(s) Derivation | O(n^2) | O(n) |
| Minimum Insertions/Deletions to Convert String A to B | Medium | LCS Difference Formula | O(n * m) | O(m) |
| Shortest Common Supersequence | Hard | LCS DP Table Backtracking | O(n * m) | O(n * m) |
| Distinct Subsequences | Hard | String Matching Count DP | O(n * m) | O(m) |
| Edit Distance | Hard | Insert / Delete / Replace DP | O(n * m) | O(m) |
| Wildcard Matching | Hard | `?` and `*` Pattern DP | O(n * m) | O(m) |
| Word Break | Medium | Dictionary Prefix Segmentation DP | O(n^2) | O(n) |

---

## 🎯 Current Roadmap
* [ ] Push remaining solved DP solutions via LeetSync
* [ ] Complete **Longest Increasing Subsequence (LIS)** module (6 problems)
* [ ] Complete **Matrix Chain Multiplication (MCM) & Partition DP** module (6 problems)
