package Practice;

import java.util.Arrays;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class NextGreatestElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();

        int[] num1 = new int[n1];

        for (int i = 0; i < num1.length; i++) {
            num1[i] = sc.nextInt();
        }
        
        int n2 = sc.nextInt();

        int[] num2 = new int[n2];

        for (int i = 0; i < num2.length; i++) {
            num2[i] = sc.nextInt();
        }

        int[] result = nextGreaterElement(num1, num2);
        System.out.println(Arrays.toString(result));
        sc.close();
    }

    public static int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int n = nums2.length;
        int[] nextGreater = new int[n];
        Arrays.fill(nextGreater, -1);

        Map<Integer, Integer> nextMap = new HashMap<>();
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && nums2[i] > nums2[stack.peekLast()]) {
                int idx = stack.removeLast();
                nextGreater[idx] = nums2[i];
            }
            stack.addLast(i);
        }

        for (int i = 0; i < n; i++) {
            nextMap.put(nums2[i], nextGreater[i]);
        }

        int[] result = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            result[i] = nextMap.getOrDefault(nums1[i], -1);
        }

        return result;
    }
}