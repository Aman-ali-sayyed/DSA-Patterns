/**
 * SUPPLEMENTARY DSA PATTERNS IN JAVA
 * Additional patterns for complete DSA coverage
 * 
 * These patterns complement the core 20 patterns
 * They handle specialized scenarios and advanced problems
 */

import java.util.*;

public class SuplmtPatterns {

    // ============================================================================ 
    // PATTERN 21: PREFIX SUM / CUMULATIVE SUM
    // Use when: Range sum queries, subarray sum problems
    // Time: O(n) preprocessing, O(1) per query
    // ============================================================================
    
    // Problem: Range Sum Query - Immutable
    static class NumArray {
        private int[] prefixSum;
        
        public NumArray(int[] nums) {
            prefixSum = new int[nums.length + 1];
            for (int i = 0; i < nums.length; i++) {
                prefixSum[i + 1] = prefixSum[i] + nums[i];
            }
        }
        
        public int sumRange(int left, int right) {
            return prefixSum[right + 1] - prefixSum[left];
        }
    }
    
    // Problem: Subarray Sum Equals K
    public static int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> prefixSumCount = new HashMap<>();
        prefixSumCount.put(0, 1);
        
        int count = 0, sum = 0;
        for (int num : nums) {
            sum += num;
            if (prefixSumCount.containsKey(sum - k)) {
                count += prefixSumCount.get(sum - k);
            }
            prefixSumCount.put(sum, prefixSumCount.getOrDefault(sum, 0) + 1);
        }
        return count;
    }
    
    // Problem: Contiguous Array (Equal 0s and 1s)
    public static int findMaxLength(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        
        int maxLen = 0, count = 0;
        for (int i = 0; i < nums.length; i++) {
            count += (nums[i] == 1) ? 1 : -1;
            
            if (map.containsKey(count)) {
                maxLen = Math.max(maxLen, i - map.get(count));
            } else {
                map.put(count, i);
            }
        }
        return maxLen;
    }
    
    // Problem: 2D Matrix Prefix Sum
    static class MatrixPrefixSum {
        private int[][] prefix;
        
        public MatrixPrefixSum(int[][] matrix) {
            if (matrix.length == 0 || matrix[0].length == 0) return;
            
            int m = matrix.length, n = matrix[0].length;
            prefix = new int[m + 1][n + 1];
            
            for (int i = 1; i <= m; i++) {
                for (int j = 1; j <= n; j++) {
                    prefix[i][j] = matrix[i-1][j-1] 
                                 + prefix[i-1][j] 
                                 + prefix[i][j-1] 
                                 - prefix[i-1][j-1];
                }
            }
        }
        
        public int sumRegion(int row1, int col1, int row2, int col2) {
            return prefix[row2+1][col2+1] 
                 - prefix[row1][col2+1] 
                 - prefix[row2+1][col1] 
                 + prefix[row1][col1];
        }
    }

    // ============================================================================
    // PATTERN 22: BIT MANIPULATION
    // Use when: Working with binary representations, XOR properties
    // Time: O(1) to O(n), Space: O(1)
    // ============================================================================
    
    // Problem: Single Number (XOR property)
    public static int singleNumber(int[] nums) {
        int result = 0;
        for (int num : nums) {
            result ^= num;
        }
        return result;
    }
    
    // Problem: Number of 1 Bits
    public static int hammingWeight(int n) {
        int count = 0;
        while (n != 0) {
            n &= (n - 1); // Remove rightmost 1
            count++;
        }
        return count;
    }
    
    // Problem: Power of Two
    public static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }
    
    // Problem: Missing Number (XOR approach)
    public static int missingNumber(int[] nums) {
        int xor = nums.length;
        for (int i = 0; i < nums.length; i++) {
            xor ^= i ^ nums[i];
        }
        return xor;
    }
    
    // Problem: Reverse Bits
    public static int reverseBits(int n) {
        int result = 0;
        for (int i = 0; i < 32; i++) {
            result = (result << 1) | (n & 1);
            n >>= 1;
        }
        return result;
    }
    
    // Problem: Count Bits (0 to n)
    public static int[] countBits(int n) {
        int[] result = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            result[i] = result[i >> 1] + (i & 1);
        }
        return result;
    }
    
    // Problem: Single Number II (appears 3 times except one)
    public static int singleNumberII(int[] nums) {
        int ones = 0, twos = 0;
        for (int num : nums) {
            ones = (ones ^ num) & ~twos;
            twos = (twos ^ num) & ~ones;
        }
        return ones;
    }

    // ============================================================================
    // PATTERN 23: GREEDY ALGORITHMS
    // Use when: Making locally optimal choices leads to global optimum
    // Time: Varies, often O(n log n) due to sorting
    // ============================================================================
    
    // Problem: Jump Game
    public static boolean canJump(int[] nums) {
        int maxReach = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i > maxReach) return false;
            maxReach = Math.max(maxReach, i + nums[i]);
        }
        return true;
    }
    
    // Problem: Jump Game II (Minimum jumps)
    public static int jump(int[] nums) {
        int jumps = 0, currentEnd = 0, farthest = 0;
        
        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);
            
            if (i == currentEnd) {
                jumps++;
                currentEnd = farthest;
            }
        }
        return jumps;
    }
    
    // Problem: Gas Station
    public static int canCompleteCircuit(int[] gas, int[] cost) {
        int totalGas = 0, totalCost = 0;
        int currentGas = 0, startIndex = 0;
        
        for (int i = 0; i < gas.length; i++) {
            totalGas += gas[i];
            totalCost += cost[i];
            currentGas += gas[i] - cost[i];
            
            if (currentGas < 0) {
                startIndex = i + 1;
                currentGas = 0;
            }
        }
        return totalGas >= totalCost ? startIndex : -1;
    }
    
    // Problem: Activity Selection (Meeting Rooms II)
    public static int minMeetingRooms(int[][] intervals) {
        if (intervals.length == 0) return 0;
        
        int[] starts = new int[intervals.length];
        int[] ends = new int[intervals.length];
        
        for (int i = 0; i < intervals.length; i++) {
            starts[i] = intervals[i][0];
            ends[i] = intervals[i][1];
        }
        
        Arrays.sort(starts);
        Arrays.sort(ends);
        
        int rooms = 0, endIdx = 0;
        for (int start : starts) {
            if (start < ends[endIdx]) {
                rooms++;
            } else {
                endIdx++;
            }
        }
        return rooms;
    }
    
    // Problem: Partition Labels
    public static List<Integer> partitionLabels(String s) {
        int[] lastIndex = new int[26];
        for (int i = 0; i < s.length(); i++) {
            lastIndex[s.charAt(i) - 'a'] = i;
        }
        
        List<Integer> result = new ArrayList<>();
        int start = 0, end = 0;
        
        for (int i = 0; i < s.length(); i++) {
            end = Math.max(end, lastIndex[s.charAt(i) - 'a']);
            if (i == end) {
                result.add(end - start + 1);
                start = i + 1;
            }
        }
        return result;
    }

    // ============================================================================
    // PATTERN 24: SEGMENT TREE / FENWICK TREE (BIT)
    // Use when: Range queries with updates
    // Time: O(log n) per operation
    // ============================================================================
    
    // Fenwick Tree (Binary Indexed Tree)
    static class FenwickTree {
        private int[] tree;
        private int n;
        
        public FenwickTree(int n) {
            this.n = n;
            tree = new int[n + 1];
        }
        
        public void update(int i, int delta) {
            while (i <= n) {
                tree[i] += delta;
                i += i & (-i); // Add last set bit
            }
        }
        
        public int query(int i) {
            int sum = 0;
            while (i > 0) {
                sum += tree[i];
                i -= i & (-i); // Remove last set bit
            }
            return sum;
        }
        
        public int rangeQuery(int left, int right) {
            return query(right) - query(left - 1);
        }
    }
    
    // Segment Tree
    static class SegmentTree {
        private int[] tree;
        private int n;
        
        public SegmentTree(int[] arr) {
            n = arr.length;
            tree = new int[4 * n];
            build(arr, 0, 0, n - 1);
        }
        
        private void build(int[] arr, int node, int start, int end) {
            if (start == end) {
                tree[node] = arr[start];
                return;
            }
            
            int mid = start + (end - start) / 2;
            build(arr, 2 * node + 1, start, mid);
            build(arr, 2 * node + 2, mid + 1, end);
            tree[node] = tree[2 * node + 1] + tree[2 * node + 2];
        }
        
        public void update(int index, int value) {
            update(0, 0, n - 1, index, value);
        }
        
        private void update(int node, int start, int end, int index, int value) {
            if (start == end) {
                tree[node] = value;
                return;
            }
            
            int mid = start + (end - start) / 2;
            if (index <= mid) {
                update(2 * node + 1, start, mid, index, value);
            } else {
                update(2 * node + 2, mid + 1, end, index, value);
            }
            tree[node] = tree[2 * node + 1] + tree[2 * node + 2];
        }
        
        public int query(int left, int right) {
            return query(0, 0, n - 1, left, right);
        }
        
        private int query(int node, int start, int end, int left, int right) {
            if (right < start || left > end) return 0;
            if (left <= start && end <= right) return tree[node];
            
            int mid = start + (end - start) / 2;
            return query(2 * node + 1, start, mid, left, right) +
                   query(2 * node + 2, mid + 1, end, left, right);
        }
    }

    // ============================================================================
    // PATTERN 25: MATH & NUMBER THEORY
    // Use when: Mathematical properties, primes, GCD, etc.
    // ============================================================================
    
    // Problem: GCD (Greatest Common Divisor)
    public static int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
    
    // Problem: LCM (Least Common Multiple)
    public static int lcm(int a, int b) {
        return (a * b) / gcd(a, b);
    }
    
    // Problem: Sieve of Eratosthenes (Find all primes up to n)
    public static List<Integer> sieveOfEratosthenes(int n) {
        boolean[] isPrime = new boolean[n + 1];
        Arrays.fill(isPrime, true);
        isPrime[0] = isPrime[1] = false;
        
        for (int i = 2; i * i <= n; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j <= n; j += i) {
                    isPrime[j] = false;
                }
            }
        }
        
        List<Integer> primes = new ArrayList<>();
        for (int i = 2; i <= n; i++) {
            if (isPrime[i]) primes.add(i);
        }
        return primes;
    }
    
    // Problem: Fast Power (x^n in O(log n))
    public static double myPow(double x, int n) {
        long N = n;
        if (N < 0) {
            x = 1 / x;
            N = -N;
        }
        
        double result = 1;
        double currentProduct = x;
        
        while (N > 0) {
            if (N % 2 == 1) {
                result *= currentProduct;
            }
            currentProduct *= currentProduct;
            N /= 2;
        }
        return result;
    }
    
    // Problem: Pascal's Triangle
    public static List<List<Integer>> generatePascalTriangle(int numRows) {
        List<List<Integer>> triangle = new ArrayList<>();
        
        for (int i = 0; i < numRows; i++) {
            List<Integer> row = new ArrayList<>();
            for (int j = 0; j <= i; j++) {
                if (j == 0 || j == i) {
                    row.add(1);
                } else {
                    row.add(triangle.get(i - 1).get(j - 1) + 
                           triangle.get(i - 1).get(j));
                }
            }
            triangle.add(row);
        }
        return triangle;
    }
    
    // Problem: Count Primes
    public static int countPrimes(int n) {
        if (n <= 2) return 0;
        
        boolean[] isPrime = new boolean[n];
        Arrays.fill(isPrime, true);
        
        for (int i = 2; i * i < n; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j < n; j += i) {
                    isPrime[j] = false;
                }
            }
        }
        
        int count = 0;
        for (int i = 2; i < n; i++) {
            if (isPrime[i]) count++;
        }
        return count;
    }

    // ============================================================================
    // PATTERN 26: RESERVOIR SAMPLING
    // Use when: Randomly selecting k items from stream of unknown size
    // Time: O(n), Space: O(k)
    // ============================================================================
    
    // Problem: Random Pick Index
    static class RandomPickIndex {
        private int[] nums;
        private Random random;
        
        public RandomPickIndex(int[] nums) {
            this.nums = nums;
            this.random = new Random();
        }
        
        public int pick(int target) {
            int count = 0, result = -1;
            for (int i = 0; i < nums.length; i++) {
                if (nums[i] == target) {
                    count++;
                    if (random.nextInt(count) == 0) {
                        result = i;
                    }
                }
            }
            return result;
        }
    }
    
    // Problem: Linked List Random Node
    static class LinkedListRandomNode {
        private ListNode head;
        private Random random;
        
        static class ListNode {
            int val;
            ListNode next;
            ListNode(int val) { this.val = val; }
        }
        
        public LinkedListRandomNode(ListNode head) {
            this.head = head;
            this.random = new Random();
        }
        
        public int getRandom() {
            ListNode current = head;
            int result = current.val;
            int count = 1;
            
            while (current != null) {
                if (random.nextInt(count) == 0) {
                    result = current.val;
                }
                count++;
                current = current.next;
            }
            return result;
        }
    }

    // ============================================================================
    // PATTERN 27: LINE SWEEP ALGORITHM
    // Use when: Interval/event-based problems
    // Time: O(n log n)
    // ============================================================================
    
    // Problem: Meeting Rooms II (Line Sweep)
    public static int minMeetingRoomsLineSweep(int[][] intervals) {
        List<int[]> events = new ArrayList<>();
        
        for (int[] interval : intervals) {
            events.add(new int[]{interval[0], 1});  // Start event
            events.add(new int[]{interval[1], -1}); // End event
        }
        
        events.sort((a, b) -> {
            if (a[0] != b[0]) return a[0] - b[0];
            return a[1] - b[1]; // End before start if same time
        });
        
        int maxRooms = 0, currentRooms = 0;
        for (int[] event : events) {
            currentRooms += event[1];
            maxRooms = Math.max(maxRooms, currentRooms);
        }
        return maxRooms;
    }
    
    // Problem: My Calendar I
    static class MyCalendar {
        private TreeMap<Integer, Integer> calendar;
        
        public MyCalendar() {
            calendar = new TreeMap<>();
        }
        
        public boolean book(int start, int end) {
            Integer prev = calendar.floorKey(start);
            Integer next = calendar.ceilingKey(start);
            
            if ((prev == null || calendar.get(prev) <= start) &&
                (next == null || end <= next)) {
                calendar.put(start, end);
                return true;
            }
            return false;
        }
    }

    // ============================================================================
    // PATTERN 28: ROLLING HASH (RABIN-KARP)
    // Use when: String matching, substring search
    // Time: O(n+m) average case
    // ============================================================================
    
    // Problem: Repeated DNA Sequences
    public static List<String> findRepeatedDnaSequences(String s) {
        Set<String> seen = new HashSet<>();
        Set<String> result = new HashSet<>();
        
        for (int i = 0; i <= s.length() - 10; i++) {
            String sequence = s.substring(i, i + 10);
            if (seen.contains(sequence)) {
                result.add(sequence);
            }
            seen.add(sequence);
        }
        return new ArrayList<>(result);
    }
    
    // Problem: Longest Duplicate Substring (Binary Search + Rolling Hash)
    public static String longestDupSubstring(String s) {
        int left = 1, right = s.length();
        String result = "";
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            String duplicate = searchDuplicate(s, mid);
            
            if (duplicate != null) {
                result = duplicate;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return result;
    }
    
    private static String searchDuplicate(String s, int length) {
        long MOD = (long)1e9 + 7;
        long base = 256;
        long hash = 0;
        long power = 1;
        
        Map<Long, List<Integer>> seen = new HashMap<>();
        
        for (int i = 0; i < length; i++) {
            hash = (hash * base + s.charAt(i)) % MOD;
            if (i < length - 1) {
                power = (power * base) % MOD;
            }
        }
        seen.computeIfAbsent(hash, k -> new ArrayList<>()).add(0);
        
        for (int i = 1; i <= s.length() - length; i++) {
            hash = ((hash - s.charAt(i - 1) * power % MOD + MOD) * base + s.charAt(i + length - 1)) % MOD;
            
            if (seen.containsKey(hash)) {
                String current = s.substring(i, i + length);
                for (int j : seen.get(hash)) {
                    if (s.substring(j, j + length).equals(current)) {
                        return current;
                    }
                }
            }
            seen.computeIfAbsent(hash, k -> new ArrayList<>()).add(i);
        }
        return null;
    }

    // ============================================================================
    // PATTERN 29: DIVIDE AND CONQUER
    // Use when: Problem can be broken into similar subproblems
    // Time: Often O(n log n)
    // ============================================================================
    
    // Problem: Merge Sort
    public static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }
    
    private static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        
        int[] L = new int[n1];
        int[] R = new int[n2];
        
        System.arraycopy(arr, left, L, 0, n1);
        System.arraycopy(arr, mid + 1, R, 0, n2);
        
        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            arr[k++] = (L[i] <= R[j]) ? L[i++] : R[j++];
        }
        
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }
    
    // Problem: Quick Sort
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }
    
    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }
    
    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    
    // Problem: Maximum Subarray (Divide and Conquer)
    public static int maxSubarrayDC(int[] nums) {
        return maxSubarrayHelper(nums, 0, nums.length - 1);
    }
    
    private static int maxSubarrayHelper(int[] nums, int left, int right) {
        if (left == right) return nums[left];
        
        int mid = left + (right - left) / 2;
        
        int leftMax = maxSubarrayHelper(nums, left, mid);
        int rightMax = maxSubarrayHelper(nums, mid + 1, right);
        int crossMax = maxCrossingSum(nums, left, mid, right);
        
        return Math.max(Math.max(leftMax, rightMax), crossMax);
    }
    
    private static int maxCrossingSum(int[] nums, int left, int mid, int right) {
        int leftSum = Integer.MIN_VALUE;
        int sum = 0;
        for (int i = mid; i >= left; i--) {
            sum += nums[i];
            leftSum = Math.max(leftSum, sum);
        }
        
        int rightSum = Integer.MIN_VALUE;
        sum = 0;
        for (int i = mid + 1; i <= right; i++) {
            sum += nums[i];
            rightSum = Math.max(rightSum, sum);
        }
        
        return leftSum + rightSum;
    }

    // ============================================================================
    // PATTERN 30: SIMULATION & GAME THEORY
    // Use when: Need to simulate a process or game
    // ============================================================================
    
    // Problem: Spiral Matrix
    public static List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        if (matrix.length == 0) return result;
        
        int top = 0, bottom = matrix.length - 1;
        int left = 0, right = matrix[0].length - 1;
        
        while (top <= bottom && left <= right) {
            for (int i = left; i <= right; i++) {
                result.add(matrix[top][i]);
            }
            top++;
            
            for (int i = top; i <= bottom; i++) {
                result.add(matrix[i][right]);
            }
            right--;
            
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    result.add(matrix[bottom][i]);
                }
                bottom--;
            }
            
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    result.add(matrix[i][left]);
                }
                left++;
            }
        }
        return result;
    }
    
    // Problem: Rotate Image
    public static void rotateImage(int[][] matrix) {
        int n = matrix.length;
        
        // Transpose
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        
        // Reverse each row
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n / 2; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[i][n - 1 - j];
                matrix[i][n - 1 - j] = temp;
            }
        }
    }
    
    // Problem: Game of Life
    public static void gameOfLife(int[][] board) {
        int m = board.length, n = board[0].length;
        int[][] dirs = {{-1,-1},{-1,0},{-1,1},{0,-1},{0,1},{1,-1},{1,0},{1,1}};
        
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int liveNeighbors = 0;
                
                for (int[] dir : dirs) {
                    int ni = i + dir[0], nj = j + dir[1];
                    if (ni >= 0 && ni < m && nj >= 0 && nj < n && 
                        Math.abs(board[ni][nj]) == 1) {
                        liveNeighbors++;
                    }
                }
                
                if (board[i][j] == 1 && (liveNeighbors < 2 || liveNeighbors > 3)) {
                    board[i][j] = -1; // Live to dead
                }
                if (board[i][j] == 0 && liveNeighbors == 3) {
                    board[i][j] = 2; // Dead to live
                }
            }
        }
        
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] > 0) board[i][j] = 1;
                else board[i][j] = 0;
            }
        }
    }

    // ============================================================================
    // MAIN METHOD - TESTING
    // ============================================================================
    
    public static void main(String[] args) {
        System.out.println("=== SUPPLEMENTARY DSA PATTERNS ===\n");
        
        // Pattern 21: Prefix Sum
        System.out.println("Pattern 21: Prefix Sum");
        int[] nums1 = {1, 1, 1};
        System.out.println("Subarray sum equals 2: " + subarraySum(nums1, 2));
        
        // Pattern 22: Bit Manipulation
        System.out.println("\nPattern 22: Bit Manipulation");
        int[] nums2 = {4, 1, 2, 1, 2};
        System.out.println("Single Number: " + singleNumber(nums2));
        
        // Pattern 23: Greedy
        System.out.println("\nPattern 23: Greedy");
        int[] nums3 = {2, 3, 1, 1, 4};
        System.out.println("Can Jump: " + canJump(nums3));
        
        // Pattern 25: Math
        System.out.println("\nPattern 25: Math & Number Theory");
        System.out.println("GCD(12, 18): " + gcd(12, 18));
        System.out.println("LCM(12, 18): " + lcm(12, 18));
        
        System.out.println("\n=== All supplementary patterns demonstrated! ===");
    }
}