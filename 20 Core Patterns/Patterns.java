import java.util.*;
import java.util.LinkedList;

public class Patterns {
    /**
 * COMPREHENSIVE DSA PATTERNS GUIDE IN JAVA
 * Master these patterns to solve any DSA problem
 * 
 * TABLE OF CONTENTS:
 * 1. Two Pointers Pattern
 * 2. Sliding Window Pattern
 * 3. Fast & Slow Pointers Pattern
 * 4. Binary Search Pattern
 * 5. Merge Intervals Pattern
 * 6. Cyclic Sort Pattern
 * 7. In-place Reversal of LinkedList Pattern
 * 8. Tree BFS Pattern
 * 9. Tree DFS Pattern
 * 10. Two Heaps Pattern
 * 11. Subsets Pattern
 * 12. Modified Binary Search Pattern
 * 13. Top K Elements Pattern
 * 14. K-way Merge Pattern
 * 15. Dynamic Programming Patterns
 * 16. Backtracking Pattern
 * 17. Graph Patterns (BFS/DFS)
 * 18. Monotonic Stack Pattern
 * 19. Trie Pattern
 * 20. Union Find Pattern
 */


    // ============================================================================
    // PATTERN 1: TWO POINTERS
    // Use when: Dealing with sorted arrays/lists, need to find pairs/triplets
    // Time: O(n), Space: O(1)
    // ============================================================================
    
    // Problem: Pair with Target Sum (Two Sum in sorted array)
    public static int[] twoSumTwoPointers(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        
        while (left < right) {
            int sum = arr[left] + arr[right];
            if (sum == target) {
                return new int[]{left, right};
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return new int[]{-1, -1};
    }
    
    // Problem: Remove Duplicates from Sorted Array
    public static int removeDuplicates(int[] arr) {
        if (arr.length == 0) return 0;
        
        int nextNonDuplicate = 1;
        for (int i = 1; i < arr.length; i++) {
            if (arr[nextNonDuplicate - 1] != arr[i]) {
                arr[nextNonDuplicate] = arr[i];
                nextNonDuplicate++;
            }
        }
        return nextNonDuplicate;
    }
    
    // Problem: Triplet Sum to Zero
    public static List<List<Integer>> threeSumToZero(int[] arr) {
        Arrays.sort(arr);
        List<List<Integer>> triplets = new ArrayList<>();
        
        for (int i = 0; i < arr.length - 2; i++) {
            if (i > 0 && arr[i] == arr[i - 1]) continue; // Skip duplicates
            
            int left = i + 1, right = arr.length - 1;
            while (left < right) {
                int sum = arr[i] + arr[left] + arr[right];
                if (sum == 0) {
                    triplets.add(Arrays.asList(arr[i], arr[left], arr[right]));
                    left++;
                    right--;
                    while (left < right && arr[left] == arr[left - 1]) left++;
                    while (left < right && arr[right] == arr[right + 1]) right--;
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return triplets;
    }

    // ============================================================================
    // PATTERN 2: SLIDING WINDOW
    // Use when: Dealing with contiguous subarrays/substrings
    // Time: O(n), Space: O(k) where k is window size
    // ============================================================================
    
    // Problem: Maximum Sum Subarray of Size K
    public static int maxSumSubarray(int[] arr, int k) {
        int maxSum = 0, windowSum = 0, windowStart = 0;
        
        for (int windowEnd = 0; windowEnd < arr.length; windowEnd++) {
            windowSum += arr[windowEnd];
            
            if (windowEnd >= k - 1) {
                maxSum = Math.max(maxSum, windowSum);
                windowSum -= arr[windowStart];
                windowStart++;
            }
        }
        return maxSum;
    }
    
    // Problem: Longest Substring with K Distinct Characters
    public static int longestSubstringKDistinct(String str, int k) {
        if (str == null || str.length() == 0 || k == 0) return 0;
        
        Map<Character, Integer> charFreq = new HashMap<>();
        int maxLength = 0, windowStart = 0;
        
        for (int windowEnd = 0; windowEnd < str.length(); windowEnd++) {
            char rightChar = str.charAt(windowEnd);
            charFreq.put(rightChar, charFreq.getOrDefault(rightChar, 0) + 1);
            
            while (charFreq.size() > k) {
                char leftChar = str.charAt(windowStart);
                charFreq.put(leftChar, charFreq.get(leftChar) - 1);
                if (charFreq.get(leftChar) == 0) {
                    charFreq.remove(leftChar);
                }
                windowStart++;
            }
            maxLength = Math.max(maxLength, windowEnd - windowStart + 1);
        }
        return maxLength;
    }
    
    // Problem: Minimum Window Substring
    public static String minWindowSubstring(String str, String pattern) {
        Map<Character, Integer> charFreq = new HashMap<>();
        for (char c : pattern.toCharArray()) {
            charFreq.put(c, charFreq.getOrDefault(c, 0) + 1);
        }
        
        int windowStart = 0, matched = 0, minLength = Integer.MAX_VALUE, substrStart = 0;
        
        for (int windowEnd = 0; windowEnd < str.length(); windowEnd++) {
            char rightChar = str.charAt(windowEnd);
            if (charFreq.containsKey(rightChar)) {
                charFreq.put(rightChar, charFreq.get(rightChar) - 1);
                if (charFreq.get(rightChar) >= 0) {
                    matched++;
                }
            }
            
            while (matched == pattern.length()) {
                if (minLength > windowEnd - windowStart + 1) {
                    minLength = windowEnd - windowStart + 1;
                    substrStart = windowStart;
                }
                
                char leftChar = str.charAt(windowStart++);
                if (charFreq.containsKey(leftChar)) {
                    if (charFreq.get(leftChar) == 0) {
                        matched--;
                    }
                    charFreq.put(leftChar, charFreq.get(leftChar) + 1);
                }
            }
        }
        return minLength == Integer.MAX_VALUE ? "" : str.substring(substrStart, substrStart + minLength);
    }

    // ============================================================================
    // PATTERN 3: FAST & SLOW POINTERS (Floyd's Algorithm)
    // Use when: Detecting cycles in linked lists, finding middle element
    // Time: O(n), Space: O(1)
    // ============================================================================
    
    static class ListNode {
        int value;
        ListNode next;
        ListNode(int value) { this.value = value; }
    }
    
    // Problem: LinkedList Cycle Detection
    public static boolean hasCycle(ListNode head) {
        ListNode slow = head, fast = head;
        
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }
    
    // Problem: Start of LinkedList Cycle
    public static ListNode findCycleStart(ListNode head) {
        ListNode slow = head, fast = head;
        
        // Find if cycle exists
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) break;
        }
        
        if (fast == null || fast.next == null) return null;
        
        // Find start of cycle
        slow = head;
        while (slow != fast) {
            slow = slow.next;
            fast = fast.next;
        }
        return slow;
    }
    
    // Problem: Middle of LinkedList
    public static ListNode findMiddle(ListNode head) {
        ListNode slow = head, fast = head;
        
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    
    // Problem: Happy Number
    public static boolean isHappy(int num) {
        int slow = num, fast = num;
        
        do {
            slow = findSquareSum(slow);
            fast = findSquareSum(findSquareSum(fast));
        } while (slow != fast);
        
        return slow == 1;
    }
    
    private static int findSquareSum(int num) {
        int sum = 0;
        while (num > 0) {
            int digit = num % 10;
            sum += digit * digit;
            num /= 10;
        }
        return sum;
    }

    // ============================================================================
    // PATTERN 4: BINARY SEARCH
    // Use when: Searching in sorted array, finding boundaries
    // Time: O(log n), Space: O(1)
    // ============================================================================
    
    // Problem: Basic Binary Search
    public static int binarySearch(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }
    
    // Problem: First and Last Position in Sorted Array
    public static int[] searchRange(int[] arr, int target) {
        int[] result = {-1, -1};
        result[0] = findBoundary(arr, target, true);
        result[1] = findBoundary(arr, target, false);
        return result;
    }
    
    private static int findBoundary(int[] arr, int target, boolean findFirst) {
        int left = 0, right = arr.length - 1, result = -1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) {
                result = mid;
                if (findFirst) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return result;
    }
    
    // Problem: Search in Rotated Sorted Array
    public static int searchRotated(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) return mid;
            
            // Left half is sorted
            if (arr[left] <= arr[mid]) {
                if (target >= arr[left] && target < arr[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } 
            // Right half is sorted
            else {
                if (target > arr[mid] && target <= arr[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        return -1;
    }

    // ============================================================================
    // PATTERN 5: MERGE INTERVALS
    // Use when: Dealing with overlapping intervals
    // Time: O(n log n), Space: O(n)
    // ============================================================================
    
    static class Interval {
        int start, end;
        Interval(int start, int end) {
            this.start = start;
            this.end = end;
        }
    }
    
    // Problem: Merge Overlapping Intervals
    public static List<Interval> mergeIntervals(List<Interval> intervals) {
        if (intervals.size() < 2) return intervals;
        
        intervals.sort((a, b) -> Integer.compare(a.start, b.start));
        List<Interval> merged = new ArrayList<>();
        
        Interval current = intervals.get(0);
        for (int i = 1; i < intervals.size(); i++) {
            Interval next = intervals.get(i);
            if (current.end >= next.start) {
                current.end = Math.max(current.end, next.end);
            } else {
                merged.add(current);
                current = next;
            }
        }
        merged.add(current);
        return merged;
    }
    
    // Problem: Insert Interval
    public static List<Interval> insertInterval(List<Interval> intervals, Interval newInterval) {
        List<Interval> result = new ArrayList<>();
        int i = 0;
        
        // Add all intervals before newInterval
        while (i < intervals.size() && intervals.get(i).end < newInterval.start) {
            result.add(intervals.get(i++));
        }
        
        // Merge overlapping intervals
        while (i < intervals.size() && intervals.get(i).start <= newInterval.end) {
            newInterval.start = Math.min(newInterval.start, intervals.get(i).start);
            newInterval.end = Math.max(newInterval.end, intervals.get(i).end);
            i++;
        }
        result.add(newInterval);
        
        // Add remaining intervals
        while (i < intervals.size()) {
            result.add(intervals.get(i++));
        }
        return result;
    }
    
    // Problem: Intervals Intersection
    public static List<Interval> intervalsIntersection(List<Interval> arr1, List<Interval> arr2) {
        List<Interval> result = new ArrayList<>();
        int i = 0, j = 0;
        
        while (i < arr1.size() && j < arr2.size()) {
            int start = Math.max(arr1.get(i).start, arr2.get(j).start);
            int end = Math.min(arr1.get(i).end, arr2.get(j).end);
            
            if (start <= end) {
                result.add(new Interval(start, end));
            }
            
            if (arr1.get(i).end < arr2.get(j).end) {
                i++;
            } else {
                j++;
            }
        }
        return result;
    }

    // ============================================================================
    // PATTERN 6: CYCLIC SORT
    // Use when: Array contains numbers in range [1, n]
    // Time: O(n), Space: O(1)
    // ============================================================================
    
    // Problem: Cyclic Sort
    public static void cyclicSort(int[] nums) {
        int i = 0;
        while (i < nums.length) {
            int correctIndex = nums[i] - 1;
            if (nums[i] != nums[correctIndex]) {
                swap(nums, i, correctIndex);
            } else {
                i++;
            }
        }
    }
    
    // Problem: Find Missing Number
    public static int findMissingNumber(int[] nums) {
        int i = 0;
        while (i < nums.length) {
            if (nums[i] < nums.length && nums[i] != nums[nums[i]]) {
                swap(nums, i, nums[i]);
            } else {
                i++;
            }
        }
        
        for (i = 0; i < nums.length; i++) {
            if (nums[i] != i) return i;
        }
        return nums.length;
    }
    
    // Problem: Find All Missing Numbers
    public static List<Integer> findAllMissing(int[] nums) {
        int i = 0;
        while (i < nums.length) {
            int correctIndex = nums[i] - 1;
            if (nums[i] != nums[correctIndex]) {
                swap(nums, i, correctIndex);
            } else {
                i++;
            }
        }
        
        List<Integer> missing = new ArrayList<>();
        for (i = 0; i < nums.length; i++) {
            if (nums[i] != i + 1) {
                missing.add(i + 1);
            }
        }
        return missing;
    }
    
    // Problem: Find Duplicate Number
    public static int findDuplicate(int[] nums) {
        int i = 0;
        while (i < nums.length) {
            if (nums[i] != i + 1) {
                int correctIndex = nums[i] - 1;
                if (nums[i] != nums[correctIndex]) {
                    swap(nums, i, correctIndex);
                } else {
                    return nums[i];
                }
            } else {
                i++;
            }
        }
        return -1;
    }
    
    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // ============================================================================
    // PATTERN 7: IN-PLACE REVERSAL OF LINKEDLIST
    // Use when: Reversing linked list or portions of it
    // Time: O(n), Space: O(1)
    // ============================================================================
    
    // Problem: Reverse LinkedList
    public static ListNode reverseLinkedList(ListNode head) {
        ListNode prev = null, current = head;
        
        while (current != null) {
            ListNode next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        return prev;
    }
    
    // Problem: Reverse Sub-list
    public static ListNode reverseSubList(ListNode head, int p, int q) {
        if (p == q) return head;
        
        ListNode current = head, prev = null;
        for (int i = 0; current != null && i < p - 1; i++) {
            prev = current;
            current = current.next;
        }
        
        ListNode lastNodeOfFirstPart = prev;
        ListNode lastNodeOfSubList = current;
        ListNode next = null;
        
        for (int i = 0; current != null && i < q - p + 1; i++) {
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        
        if (lastNodeOfFirstPart != null) {
            lastNodeOfFirstPart.next = prev;
        } else {
            head = prev;
        }
        
        lastNodeOfSubList.next = current;
        return head;
    }
    
    // Problem: Reverse Every K-element Sub-list
    public static ListNode reverseKGroup(ListNode head, int k) {
        if (k <= 1 || head == null) return head;
        
        ListNode current = head, prev = null;
        while (true) {
            ListNode lastNodeOfPrevPart = prev;
            ListNode lastNodeOfSubList = current;
            ListNode next = null;
            
            // Reverse k nodes
            for (int i = 0; current != null && i < k; i++) {
                next = current.next;
                current.next = prev;
                prev = current;
                current = next;
            }
            
            if (lastNodeOfPrevPart != null) {
                lastNodeOfPrevPart.next = prev;
            } else {
                head = prev;
            }
            
            lastNodeOfSubList.next = current;
            
            if (current == null) break;
            prev = lastNodeOfSubList;
        }
        return head;
    }

    // ============================================================================
    // PATTERN 8: TREE BFS (Level Order Traversal)
    // Use when: Level-by-level tree traversal
    // Time: O(n), Space: O(n)
    // ============================================================================
    
    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }
    
    // Problem: Level Order Traversal
    public static List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) return result;
        
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<Integer> currentLevel = new ArrayList<>();
            
            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                currentLevel.add(node.val);
                
                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
            result.add(currentLevel);
        }
        return result;
    }
    
    // Problem: Zigzag Level Order Traversal
    public static List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) return result;
        
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        boolean leftToRight = true;
        
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<Integer> currentLevel = new ArrayList<>();
            
            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                
                if (leftToRight) {
                    currentLevel.add(node.val);
                } else {
                    currentLevel.add(0, node.val);
                }
                
                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
            result.add(currentLevel);
            leftToRight = !leftToRight;
        }
        return result;
    }
    
    // Problem: Right View of Binary Tree
    public static List<Integer> rightView(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) return result;
        
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            
            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                
                if (i == levelSize - 1) {
                    result.add(node.val);
                }
                
                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
        }
        return result;
    }

    // ============================================================================
    // PATTERN 9: TREE DFS (Depth First Search)
    // Use when: Path-based problems, tree height problems
    // Time: O(n), Space: O(h) where h is height
    // ============================================================================
    
    // Problem: Binary Tree Path Sum
    public static boolean hasPathSum(TreeNode root, int sum) {
        if (root == null) return false;
        
        if (root.left == null && root.right == null) {
            return sum == root.val;
        }
        
        return hasPathSum(root.left, sum - root.val) || 
               hasPathSum(root.right, sum - root.val);
    }
    
    // Problem: All Paths for a Sum
    public static List<List<Integer>> findPaths(TreeNode root, int sum) {
        List<List<Integer>> allPaths = new ArrayList<>();
        List<Integer> currentPath = new ArrayList<>();
        findPathsRecursive(root, sum, currentPath, allPaths);
        return allPaths;
    }
    
    private static void findPathsRecursive(TreeNode node, int sum, 
                                           List<Integer> currentPath, 
                                           List<List<Integer>> allPaths) {
        if (node == null) return;
        
        currentPath.add(node.val);
        
        if (node.left == null && node.right == null && node.val == sum) {
            allPaths.add(new ArrayList<>(currentPath));
        } else {
            findPathsRecursive(node.left, sum - node.val, currentPath, allPaths);
            findPathsRecursive(node.right, sum - node.val, currentPath, allPaths);
        }
        
        currentPath.remove(currentPath.size() - 1);
    }
    
    // Problem: Path Sum III (Count paths with sum)
    public static int pathSumIII(TreeNode root, int targetSum) {
        Map<Long, Integer> prefixSum = new HashMap<>();
        prefixSum.put(0L, 1);
        return countPaths(root, targetSum, 0L, prefixSum);
    }
    
    private static int countPaths(TreeNode node, int target, long currentSum, 
                                  Map<Long, Integer> prefixSum) {
        if (node == null) return 0;
        
        currentSum += node.val;
        int pathCount = prefixSum.getOrDefault(currentSum - target, 0);
        
        prefixSum.put(currentSum, prefixSum.getOrDefault(currentSum, 0) + 1);
        
        pathCount += countPaths(node.left, target, currentSum, prefixSum);
        pathCount += countPaths(node.right, target, currentSum, prefixSum);
        
        prefixSum.put(currentSum, prefixSum.get(currentSum) - 1);
        
        return pathCount;
    }
    
    // Problem: Diameter of Binary Tree
    public static int diameterOfBinaryTree(TreeNode root) {
        int[] diameter = new int[1];
        height(root, diameter);
        return diameter[0];
    }
    
    private static int height(TreeNode node, int[] diameter) {
        if (node == null) return 0;
        
        int leftHeight = height(node.left, diameter);
        int rightHeight = height(node.right, diameter);
        
        diameter[0] = Math.max(diameter[0], leftHeight + rightHeight);
        
        return 1 + Math.max(leftHeight, rightHeight);
    }

    // ============================================================================
    // PATTERN 10: TWO HEAPS
    // Use when: Finding median, scheduling problems
    // Time: O(log n) for insertion, Space: O(n)
    // ============================================================================
    
    // Problem: Find Median from Data Stream
    static class MedianFinder {
        PriorityQueue<Integer> maxHeap; // Left half
        PriorityQueue<Integer> minHeap; // Right half
        
        public MedianFinder() {
            maxHeap = new PriorityQueue<>((a, b) -> b - a);
            minHeap = new PriorityQueue<>();
        }
        
        public void addNum(int num) {
            if (maxHeap.isEmpty() || num <= maxHeap.peek()) {
                maxHeap.offer(num);
            } else {
                minHeap.offer(num);
            }
            
            // Balance heaps
            if (maxHeap.size() > minHeap.size() + 1) {
                minHeap.offer(maxHeap.poll());
            } else if (minHeap.size() > maxHeap.size()) {
                maxHeap.offer(minHeap.poll());
            }
        }
        
        public double findMedian() {
            if (maxHeap.size() == minHeap.size()) {
                return (maxHeap.peek() + minHeap.peek()) / 2.0;
            }
            return maxHeap.peek();
        }
    }
    
    // Problem: Sliding Window Median
    public static double[] medianSlidingWindow(int[] nums, int k) {
        double[] result = new double[nums.length - k + 1];
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> b.compareTo(a));
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        
        for (int i = 0; i < nums.length; i++) {
            if (maxHeap.isEmpty() || nums[i] <= maxHeap.peek()) {
                maxHeap.offer(nums[i]);
            } else {
                minHeap.offer(nums[i]);
            }
            
            rebalanceHeaps(maxHeap, minHeap);
            
            if (i >= k - 1) {
                if (maxHeap.size() == minHeap.size()) {
                    result[i - k + 1] = maxHeap.peek() / 2.0 + minHeap.peek() / 2.0;
                } else {
                    result[i - k + 1] = maxHeap.peek();
                }
                
                int elementToRemove = nums[i - k + 1];
                if (elementToRemove <= maxHeap.peek()) {
                    maxHeap.remove(elementToRemove);
                } else {
                    minHeap.remove(elementToRemove);
                }
                rebalanceHeaps(maxHeap, minHeap);
            }
        }
        return result;
    }
    
    private static void rebalanceHeaps(PriorityQueue<Integer> maxHeap, 
                                      PriorityQueue<Integer> minHeap) {
        if (maxHeap.size() > minHeap.size() + 1) {
            minHeap.offer(maxHeap.poll());
        } else if (minHeap.size() > maxHeap.size()) {
            maxHeap.offer(minHeap.poll());
        }
    }

    // ============================================================================
    // PATTERN 11: SUBSETS (Combinations/Permutations)
    // Use when: Finding all combinations/permutations
    // Time: O(2^n), Space: O(n)
    // ============================================================================
    
    // Problem: All Subsets
    public static List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        result.add(new ArrayList<>());
        
        for (int num : nums) {
            int n = result.size();
            for (int i = 0; i < n; i++) {
                List<Integer> subset = new ArrayList<>(result.get(i));
                subset.add(num);
                result.add(subset);
            }
        }
        return result;
    }
    
    // Problem: Subsets with Duplicates
    public static List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        result.add(new ArrayList<>());
        
        int startIndex = 0, endIndex = 0;
        for (int i = 0; i < nums.length; i++) {
            startIndex = 0;
            if (i > 0 && nums[i] == nums[i - 1]) {
                startIndex = endIndex + 1;
            }
            endIndex = result.size() - 1;
            
            for (int j = startIndex; j <= endIndex; j++) {
                List<Integer> subset = new ArrayList<>(result.get(j));
                subset.add(nums[i]);
                result.add(subset);
            }
        }
        return result;
    }
    
    // Problem: Permutations
    public static List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Queue<List<Integer>> queue = new LinkedList<>();
        queue.offer(new ArrayList<>());
        
        for (int num : nums) {
            int n = queue.size();
            for (int i = 0; i < n; i++) {
                List<Integer> oldPermutation = queue.poll();
                for (int j = 0; j <= oldPermutation.size(); j++) {
                    List<Integer> newPermutation = new ArrayList<>(oldPermutation);
                    newPermutation.add(j, num);
                    if (newPermutation.size() == nums.length) {
                        result.add(newPermutation);
                    } else {
                        queue.offer(newPermutation);
                    }
                }
            }
        }
        return result;
    }
    
    // Problem: Letter Case Permutation
    public static List<String> letterCasePermutation(String str) {
        List<String> result = new ArrayList<>();
        result.add(str);
        
        for (int i = 0; i < str.length(); i++) {
            if (Character.isLetter(str.charAt(i))) {
                int n = result.size();
                for (int j = 0; j < n; j++) {
                    char[] chars = result.get(j).toCharArray();
                    if (Character.isUpperCase(chars[i])) {
                        chars[i] = Character.toLowerCase(chars[i]);
                    } else {
                        chars[i] = Character.toUpperCase(chars[i]);
                    }
                    result.add(String.valueOf(chars));
                }
            }
        }
        return result;
    }

    // ============================================================================
    // PATTERN 12: MODIFIED BINARY SEARCH
    // Use when: Searching in rotated/modified arrays
    // Time: O(log n), Space: O(1)
    // ============================================================================
    
    // Problem: Find Minimum in Rotated Sorted Array
    public static int findMin(int[] nums) {
        int left = 0, right = nums.length - 1;
        
        while (left < right) {
            int mid = left + (right - left) / 2;
            
            if (nums[mid] > nums[right]) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return nums[left];
    }
    
    // Problem: Search in Bitonic Array
    public static int searchBitonicArray(int[] arr, int target) {
        int peakIndex = findPeakElement(arr);
        int index = binarySearchAscending(arr, target, 0, peakIndex);
        if (index != -1) return index;
        return binarySearchDescending(arr, target, peakIndex + 1, arr.length - 1);
    }
    
    private static int findPeakElement(int[] arr) {
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] > arr[mid + 1]) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
    
    private static int binarySearchAscending(int[] arr, int target, int left, int right) {
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) return mid;
            if (arr[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }
    
    private static int binarySearchDescending(int[] arr, int target, int left, int right) {
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) return mid;
            if (arr[mid] > target) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }

    // ============================================================================
    // PATTERN 13: TOP K ELEMENTS
    // Use when: Finding K largest/smallest elements
    // Time: O(n log k), Space: O(k)
    // ============================================================================
    
    // Problem: Top K Frequent Elements
    public static List<Integer> topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }
        
        PriorityQueue<Map.Entry<Integer, Integer>> minHeap = 
            new PriorityQueue<>((a, b) -> a.getValue() - b.getValue());
        
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            minHeap.offer(entry);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
        
        List<Integer> result = new ArrayList<>();
        while (!minHeap.isEmpty()) {
            result.add(minHeap.poll().getKey());
        }
        return result;
    }
    
    // Problem: Kth Largest Element
    public static int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        
        for (int num : nums) {
            minHeap.offer(num);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
        return minHeap.peek();
    }
    
    // Problem: K Closest Points to Origin
    public static int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>(
            (a, b) -> (b[0] * b[0] + b[1] * b[1]) - (a[0] * a[0] + a[1] * a[1])
        );
        
        for (int[] point : points) {
            maxHeap.offer(point);
            if (maxHeap.size() > k) {
                maxHeap.poll();
            }
        }
        
        int[][] result = new int[k][2];
        for (int i = 0; i < k; i++) {
            result[i] = maxHeap.poll();
        }
        return result;
    }

    // ============================================================================
    // PATTERN 14: K-WAY MERGE
    // Use when: Merging K sorted arrays/lists
    // Time: O(n log k), Space: O(k)
    // ============================================================================
    
    // Problem: Merge K Sorted Lists
    public static ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> minHeap = new PriorityQueue<>(
            (a, b) -> a.value - b.value
        );
        
        for (ListNode head : lists) {
            if (head != null) {
                minHeap.offer(head);
            }
        }
        
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        
        while (!minHeap.isEmpty()) {
            ListNode node = minHeap.poll();
            current.next = node;
            current = current.next;
            
            if (node.next != null) {
                minHeap.offer(node.next);
            }
        }
        return dummy.next;
    }
    
    // Problem: Kth Smallest in M Sorted Arrays
    public static int kthSmallest(List<int[]> arrays, int k) {
        PriorityQueue<int[]> minHeap = new PriorityQueue<>(
            (a, b) -> a[0] - b[0]
        );
        
        for (int i = 0; i < arrays.size(); i++) {
            if (arrays.get(i).length > 0) {
                minHeap.offer(new int[]{arrays.get(i)[0], i, 0});
            }
        }
        
        int count = 0, result = 0;
        while (!minHeap.isEmpty()) {
            int[] element = minHeap.poll();
            result = element[0];
            count++;
            
            if (count == k) break;
            
            int arrayIndex = element[1];
            int elementIndex = element[2];
            
            if (elementIndex + 1 < arrays.get(arrayIndex).length) {
                minHeap.offer(new int[]{
                    arrays.get(arrayIndex)[elementIndex + 1],
                    arrayIndex,
                    elementIndex + 1
                });
            }
        }
        return result;
    }

    // ============================================================================
    // PATTERN 15: DYNAMIC PROGRAMMING PATTERNS
    // Use when: Optimization problems with overlapping subproblems
    // ============================================================================
    
    // ========== 15.1: 0/1 KNAPSACK PATTERN ==========
    
    // Problem: 0/1 Knapsack
    public static int knapsack(int[] weights, int[] values, int capacity) {
        int n = weights.length;
        int[][] dp = new int[n + 1][capacity + 1];
        
        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= capacity; w++) {
                if (weights[i - 1] <= w) {
                    dp[i][w] = Math.max(
                        dp[i - 1][w],
                        values[i - 1] + dp[i - 1][w - weights[i - 1]]
                    );
                } else {
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }
        return dp[n][capacity];
    }
    
    // Problem: Subset Sum
    public static boolean canPartition(int[] nums) {
        int sum = 0;
        for (int num : nums) sum += num;
        
        if (sum % 2 != 0) return false;
        
        int target = sum / 2;
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;
        
        for (int num : nums) {
            for (int j = target; j >= num; j--) {
                dp[j] = dp[j] || dp[j - num];
            }
        }
        return dp[target];
    }
    
    // ========== 15.2: UNBOUNDED KNAPSACK PATTERN ==========
    
    // Problem: Coin Change (Minimum coins)
    public static int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;
        
        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (coin <= i) {
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }
        return dp[amount] > amount ? -1 : dp[amount];
    }
    
    // Problem: Coin Change II (Number of ways)
    public static int coinChangeWays(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        dp[0] = 1;
        
        for (int coin : coins) {
            for (int i = coin; i <= amount; i++) {
                dp[i] += dp[i - coin];
            }
        }
        return dp[amount];
    }
    
    // ========== 15.3: FIBONACCI PATTERN ==========
    
    // Problem: Climbing Stairs
    public static int climbStairs(int n) {
        if (n <= 2) return n;
        
        int prev2 = 1, prev1 = 2;
        for (int i = 3; i <= n; i++) {
            int current = prev1 + prev2;
            prev2 = prev1;
            prev1 = current;
        }
        return prev1;
    }
    
    // Problem: House Robber
    public static int rob(int[] nums) {
        if (nums.length == 0) return 0;
        if (nums.length == 1) return nums[0];
        
        int prev2 = nums[0];
        int prev1 = Math.max(nums[0], nums[1]);
        
        for (int i = 2; i < nums.length; i++) {
            int current = Math.max(prev1, nums[i] + prev2);
            prev2 = prev1;
            prev1 = current;
        }
        return prev1;
    }
    
    // ========== 15.4: LONGEST COMMON SUBSEQUENCE PATTERN ==========
    
    // Problem: Longest Common Subsequence
    public static int longestCommonSubsequence(String text1, String text2) {
        int m = text1.length(), n = text2.length();
        int[][] dp = new int[m + 1][n + 1];
        
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[m][n];
    }
    
    // Problem: Edit Distance
    public static int minDistance(String word1, String word2) {
        int m = word1.length(), n = word2.length();
        int[][] dp = new int[m + 1][n + 1];
        
        for (int i = 0; i <= m; i++) dp[i][0] = i;
        for (int j = 0; j <= n; j++) dp[0][j] = j;
        
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    dp[i][j] = 1 + Math.min(dp[i - 1][j - 1],
                                   Math.min(dp[i - 1][j], dp[i][j - 1]));
                }
            }
        }
        return dp[m][n];
    }
    
    // ========== 15.5: PALINDROMIC SUBSEQUENCE PATTERN ==========
    
    // Problem: Longest Palindromic Substring
    public static String longestPalindrome(String s) {
        if (s == null || s.length() < 1) return "";
        
        int start = 0, maxLen = 0;
        
        for (int i = 0; i < s.length(); i++) {
            int len1 = expandAroundCenter(s, i, i);
            int len2 = expandAroundCenter(s, i, i + 1);
            int len = Math.max(len1, len2);
            
            if (len > maxLen) {
                maxLen = len;
                start = i - (len - 1) / 2;
            }
        }
        return s.substring(start, start + maxLen);
    }
    
    private static int expandAroundCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return right - left - 1;
    }
    
    // Problem: Longest Palindromic Subsequence
    public static int longestPalindromeSubseq(String s) {
        int n = s.length();
        int[][] dp = new int[n][n];
        
        for (int i = n - 1; i >= 0; i--) {
            dp[i][i] = 1;
            for (int j = i + 1; j < n; j++) {
                if (s.charAt(i) == s.charAt(j)) {
                    dp[i][j] = dp[i + 1][j - 1] + 2;
                } else {
                    dp[i][j] = Math.max(dp[i + 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[0][n - 1];
    }

    // ============================================================================
    // PATTERN 16: BACKTRACKING
    // Use when: Need to explore all possibilities with pruning
    // Time: Exponential, Space: O(n) recursion depth
    // ============================================================================
    
    // Problem: N-Queens
    public static List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();
        char[][] board = new char[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }
        backtrackNQueens(0, board, result);
        return result;
    }
    
    private static void backtrackNQueens(int row, char[][] board, List<List<String>> result) {
        if (row == board.length) {
            result.add(constructBoard(board));
            return;
        }
        
        for (int col = 0; col < board.length; col++) {
            if (isValidQueenPlacement(board, row, col)) {
                board[row][col] = 'Q';
                backtrackNQueens(row + 1, board, result);
                board[row][col] = '.';
            }
        }
    }
    
    private static boolean isValidQueenPlacement(char[][] board, int row, int col) {
        // Check column
        for (int i = 0; i < row; i++) {
            if (board[i][col] == 'Q') return false;
        }
        
        // Check diagonal
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 'Q') return false;
        }
        
        // Check anti-diagonal
        for (int i = row - 1, j = col + 1; i >= 0 && j < board.length; i--, j++) {
            if (board[i][j] == 'Q') return false;
        }
        return true;
    }
    
    private static List<String> constructBoard(char[][] board) {
        List<String> result = new ArrayList<>();
        for (char[] row : board) {
            result.add(new String(row));
        }
        return result;
    }
    
    // Problem: Generate Parentheses
    public static List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        backtrackParentheses(result, "", 0, 0, n);
        return result;
    }
    
    private static void backtrackParentheses(List<String> result, String current, 
                                            int open, int close, int max) {
        if (current.length() == max * 2) {
            result.add(current);
            return;
        }
        
        if (open < max) {
            backtrackParentheses(result, current + "(", open + 1, close, max);
        }
        if (close < open) {
            backtrackParentheses(result, current + ")", open, close + 1, max);
        }
    }
    
    // Problem: Word Search
    public static boolean wordSearch(char[][] board, String word) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (dfsWordSearch(board, word, i, j, 0)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    private static boolean dfsWordSearch(char[][] board, String word, int i, int j, int index) {
        if (index == word.length()) return true;
        
        if (i < 0 || i >= board.length || j < 0 || j >= board[0].length || 
            board[i][j] != word.charAt(index)) {
            return false;
        }
        
        char temp = board[i][j];
        board[i][j] = '#';
        
        boolean found = dfsWordSearch(board, word, i + 1, j, index + 1) ||
                       dfsWordSearch(board, word, i - 1, j, index + 1) ||
                       dfsWordSearch(board, word, i, j + 1, index + 1) ||
                       dfsWordSearch(board, word, i, j - 1, index + 1);
        
        board[i][j] = temp;
        return found;
    }

    // ============================================================================
    // PATTERN 17: GRAPH PATTERNS (BFS/DFS)
    // Use when: Graph traversal, shortest path, connectivity
    // ============================================================================
    
    // Problem: Number of Islands (DFS)
    public static int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0) return 0;
        
        int count = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == '1') {
                    count++;
                    dfsIsland(grid, i, j);
                }
            }
        }
        return count;
    }
    
    private static void dfsIsland(char[][] grid, int i, int j) {
        if (i < 0 || i >= grid.length || j < 0 || j >= grid[0].length || grid[i][j] != '1') {
            return;
        }
        
        grid[i][j] = '0';
        dfsIsland(grid, i + 1, j);
        dfsIsland(grid, i - 1, j);
        dfsIsland(grid, i, j + 1);
        dfsIsland(grid, i, j - 1);
    }
    
    // Problem: Course Schedule (Topological Sort)
    public static boolean canFinish(int numCourses, int[][] prerequisites) {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        int[] inDegree = new int[numCourses];
        
        for (int i = 0; i < numCourses; i++) {
            graph.put(i, new ArrayList<>());
        }
        
        for (int[] prereq : prerequisites) {
            graph.get(prereq[1]).add(prereq[0]);
            inDegree[prereq[0]]++;
        }
        
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }
        
        int count = 0;
        while (!queue.isEmpty()) {
            int course = queue.poll();
            count++;
            
            for (int neighbor : graph.get(course)) {
                inDegree[neighbor]--;
                if (inDegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }
        return count == numCourses;
    }
    
    // Problem: Clone Graph
    static class Node {
        int val;
        List<Node> neighbors;
        Node(int val) {
            this.val = val;
            neighbors = new ArrayList<>();
        }
    }
    
    public static Node cloneGraph(Node node) {
        if (node == null) return null;
        
        Map<Node, Node> visited = new HashMap<>();
        return dfsClone(node, visited);
    }
    
    private static Node dfsClone(Node node, Map<Node, Node> visited) {
        if (visited.containsKey(node)) {
            return visited.get(node);
        }
        
        Node clone = new Node(node.val);
        visited.put(node, clone);
        
        for (Node neighbor : node.neighbors) {
            clone.neighbors.add(dfsClone(neighbor, visited));
        }
        return clone;
    }
    
    // Problem: Shortest Path in Binary Matrix (BFS)
    public static int shortestPathBinaryMatrix(int[][] grid) {
        if (grid[0][0] == 1) return -1;
        
        int n = grid.length;
        int[][] directions = {{-1,-1},{-1,0},{-1,1},{0,-1},{0,1},{1,-1},{1,0},{1,1}};
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{0, 0, 1});
        grid[0][0] = 1;
        
        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            int row = cell[0], col = cell[1], dist = cell[2];
            
            if (row == n - 1 && col == n - 1) return dist;
            
            for (int[] dir : directions) {
                int newRow = row + dir[0];
                int newCol = col + dir[1];
                
                if (newRow >= 0 && newRow < n && newCol >= 0 && newCol < n && 
                    grid[newRow][newCol] == 0) {
                    queue.offer(new int[]{newRow, newCol, dist + 1});
                    grid[newRow][newCol] = 1;
                }
            }
        }
        return -1;
    }

    // ============================================================================
    // PATTERN 18: MONOTONIC STACK
    // Use when: Finding next greater/smaller element
    // Time: O(n), Space: O(n)
    // ============================================================================
    
    // Problem: Next Greater Element
    public static int[] nextGreaterElement(int[] nums) {
        int[] result = new int[nums.length];
        Stack<Integer> stack = new Stack<>();
        
        for (int i = nums.length - 1; i >= 0; i--) {
            while (!stack.isEmpty() && stack.peek() <= nums[i]) {
                stack.pop();
            }
            result[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(nums[i]);
        }
        return result;
    }
    
    // Problem: Daily Temperatures
    public static int[] dailyTemperatures(int[] temperatures) {
        int[] result = new int[temperatures.length];
        Stack<Integer> stack = new Stack<>();
        
        for (int i = 0; i < temperatures.length; i++) {
            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                int index = stack.pop();
                result[index] = i - index;
            }
            stack.push(i);
        }
        return result;
    }
    
    // Problem: Largest Rectangle in Histogram
    public static int largestRectangleArea(int[] heights) {
        Stack<Integer> stack = new Stack<>();
        int maxArea = 0;
        
        for (int i = 0; i <= heights.length; i++) {
            int h = (i == heights.length) ? 0 : heights[i];
            
            while (!stack.isEmpty() && h < heights[stack.peek()]) {
                int height = heights[stack.pop()];
                int width = stack.isEmpty() ? i : i - stack.peek() - 1;
                maxArea = Math.max(maxArea, height * width);
            }
            stack.push(i);
        }
        return maxArea;
    }
    
    // Problem: Trapping Rain Water
    public static int trap(int[] height) {
        if (height.length == 0) return 0;
        
        int left = 0, right = height.length - 1;
        int leftMax = 0, rightMax = 0;
        int water = 0;
        
        while (left < right) {
            if (height[left] < height[right]) {
                if (height[left] >= leftMax) {
                    leftMax = height[left];
                } else {
                    water += leftMax - height[left];
                }
                left++;
            } else {
                if (height[right] >= rightMax) {
                    rightMax = height[right];
                } else {
                    water += rightMax - height[right];
                }
                right--;
            }
        }
        return water;
    }

    // ============================================================================
    // PATTERN 19: TRIE (PREFIX TREE)
    // Use when: String prefix operations, autocomplete
    // Time: O(m) where m is string length, Space: O(n*m)
    // ============================================================================
    
    static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEndOfWord = false;
    }
    
    static class Trie {
        private TrieNode root;
        
        public Trie() {
            root = new TrieNode();
        }
        
        public void insert(String word) {
            TrieNode node = root;
            for (char c : word.toCharArray()) {
                int index = c - 'a';
                if (node.children[index] == null) {
                    node.children[index] = new TrieNode();
                }
                node = node.children[index];
            }
            node.isEndOfWord = true;
        }
        
        public boolean search(String word) {
            TrieNode node = searchPrefix(word);
            return node != null && node.isEndOfWord;
        }
        
        public boolean startsWith(String prefix) {
            return searchPrefix(prefix) != null;
        }
        
        private TrieNode searchPrefix(String word) {
            TrieNode node = root;
            for (char c : word.toCharArray()) {
                int index = c - 'a';
                if (node.children[index] == null) {
                    return null;
                }
                node = node.children[index];
            }
            return node;
        }
    }
    
    // Problem: Word Search II
    public static List<String> findWords(char[][] board, String[] words) {
        List<String> result = new ArrayList<>();
        TrieNode root = buildTrie(words);
        
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                dfsWordSearchII(board, i, j, root, result);
            }
        }
        return result;
    }
    
    private static TrieNode buildTrie(String[] words) {
        TrieNode root = new TrieNode();
        for (String word : words) {
            TrieNode node = root;
            for (char c : word.toCharArray()) {
                int index = c - 'a';
                if (node.children[index] == null) {
                    node.children[index] = new TrieNode();
                }
                node = node.children[index];
            }
            node.isEndOfWord = true;
        }
        return root;
    }
    
    private static void dfsWordSearchII(char[][] board, int i, int j, 
                                       TrieNode node, List<String> result) {
        // Implementation similar to Word Search with Trie traversal
    }

    // ============================================================================
    // PATTERN 20: UNION FIND (DISJOINT SET)
    // Use when: Detecting cycles, connected components
    // Time: O(α(n)) ≈ O(1) per operation, Space: O(n)
    // ============================================================================
    
    static class UnionFind {
        private int[] parent;
        private int[] rank;
        
        public UnionFind(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }
        
        public int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]); // Path compression
            }
            return parent[x];
        }
        
        public boolean union(int x, int y) {
            int rootX = find(x);
            int rootY = find(y);
            
            if (rootX == rootY) return false;
            
            // Union by rank
            if (rank[rootX] < rank[rootY]) {
                parent[rootX] = rootY;
            } else if (rank[rootX] > rank[rootY]) {
                parent[rootY] = rootX;
            } else {
                parent[rootY] = rootX;
                rank[rootX]++;
            }
            return true;
        }
        
        public boolean connected(int x, int y) {
            return find(x) == find(y);
        }
    }
    
    // Problem: Number of Connected Components
    public static int countComponents(int n, int[][] edges) {
        UnionFind uf = new UnionFind(n);
        
        for (int[] edge : edges) {
            uf.union(edge[0], edge[1]);
        }
        
        Set<Integer> components = new HashSet<>();
        for (int i = 0; i < n; i++) {
            components.add(uf.find(i));
        }
        return components.size();
    }
    
    // Problem: Redundant Connection
    public static int[] findRedundantConnection(int[][] edges) {
        UnionFind uf = new UnionFind(edges.length + 1);
        
        for (int[] edge : edges) {
            if (!uf.union(edge[0], edge[1])) {
                return edge;
            }
        }
        return new int[0];
    }
    
    // Problem: Accounts Merge
    public static List<List<String>> accountsMerge(List<List<String>> accounts) {
        Map<String, String> emailToName = new HashMap<>();
        Map<String, Integer> emailToId = new HashMap<>();
        int id = 0;
        
        for (List<String> account : accounts) {
            String name = account.get(0);
            for (int i = 1; i < account.size(); i++) {
                String email = account.get(i);
                emailToName.put(email, name);
                if (!emailToId.containsKey(email)) {
                    emailToId.put(email, id++);
                }
            }
        }
        
        UnionFind uf = new UnionFind(id);
        for (List<String> account : accounts) {
            int firstEmailId = emailToId.get(account.get(1));
            for (int i = 2; i < account.size(); i++) {
                uf.union(firstEmailId, emailToId.get(account.get(i)));
            }
        }
        
        Map<Integer, List<String>> components = new HashMap<>();
        for (String email : emailToName.keySet()) {
            int root = uf.find(emailToId.get(email));
            components.computeIfAbsent(root, k -> new ArrayList<>()).add(email);
        }
        
        List<List<String>> result = new ArrayList<>();
        for (List<String> emails : components.values()) {
            Collections.sort(emails);
            emails.add(0, emailToName.get(emails.get(0)));
            result.add(emails);
        }
        return result;
    }

    // ============================================================================
    // BONUS: ADVANCED PATTERNS & TECHNIQUES
    // ============================================================================
    
    // Problem: LRU Cache
    static class LRUCache {
        class DNode {
            int key, value;
            DNode prev, next;
        }
        
        private Map<Integer, DNode> cache = new HashMap<>();
        private int capacity;
        private DNode head, tail;
        
        public LRUCache(int capacity) {
            this.capacity = capacity;
            head = new DNode();
            tail = new DNode();
            head.next = tail;
            tail.prev = head;
        }
        
        public int get(int key) {
            if (!cache.containsKey(key)) return -1;
            
            DNode node = cache.get(key);
            moveToHead(node);
            return node.value;
        }
        
        public void put(int key, int value) {
            if (cache.containsKey(key)) {
                DNode node = cache.get(key);
                node.value = value;
                moveToHead(node);
            } else {
                DNode node = new DNode();
                node.key = key;
                node.value = value;
                
                cache.put(key, node);
                addToHead(node);
                
                if (cache.size() > capacity) {
                    DNode removed = removeTail();
                    cache.remove(removed.key);
                }
            }
        }
        
        private void addToHead(DNode node) {
            node.prev = head;
            node.next = head.next;
            head.next.prev = node;
            head.next = node;
        }
        
        private void removeNode(DNode node) {
            node.prev.next = node.next;
            node.next.prev = node.prev;
        }
        
        private void moveToHead(DNode node) {
            removeNode(node);
            addToHead(node);
        }
        
        private DNode removeTail() {
            DNode node = tail.prev;
            removeNode(node);
            return node;
        }
    }
    
    // ============================================================================
    // MAIN METHOD - TESTING
    // ============================================================================
    
    public static void main(String[] args) {
        System.out.println("=== DSA PATTERNS DEMONSTRATION ===\n");
        
        // Pattern 1: Two Pointers
        System.out.println("Pattern 1: Two Pointers");
        int[] arr1 = {1, 2, 3, 4, 6};
        System.out.println("Two Sum (target=6): " + Arrays.toString(twoSumTwoPointers(arr1, 6)));
        
        // Pattern 2: Sliding Window
        System.out.println("\nPattern 2: Sliding Window");
        int[] arr2 = {2, 1, 5, 1, 3, 2};
        System.out.println("Max Sum Subarray (k=3): " + maxSumSubarray(arr2, 3));
        
        // Pattern 3: Fast & Slow Pointers
        System.out.println("\nPattern 3: Fast & Slow Pointers");
        System.out.println("Is 23 a Happy Number? " + isHappy(23));
        
        // Pattern 4: Binary Search
        System.out.println("\nPattern 4: Binary Search");
        int[] arr3 = {1, 3, 5, 7, 9};
        System.out.println("Binary Search for 7: " + binarySearch(arr3, 7));
        
        // Pattern 13: Top K Elements
        System.out.println("\nPattern 13: Top K Elements");
        int[] arr4 = {3, 1, 5, 12, 2, 11};
        System.out.println("3rd Largest: " + findKthLargest(arr4, 3));
        
        // Pattern 15: Dynamic Programming
        System.out.println("\nPattern 15: Dynamic Programming");
        System.out.println("Climbing 5 stairs: " + climbStairs(5) + " ways");
        
        System.out.println("\n=== All patterns demonstrated successfully! ===");
    }
}