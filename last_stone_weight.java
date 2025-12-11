import java.util.Collections;
import java.util.PriorityQueue;

class Solution {

    public int lastStoneWeight(int[] stones) {
        // Max-heap
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        // Add all stones to the heap
        for (int stone : stones) {
            maxHeap.add(stone);
        }

        // Continue until only one or zero stones remain
        while (maxHeap.size() > 1) {
            int y = maxHeap.poll(); // heaviest
            int x = maxHeap.poll(); // second heaviest

            if (y != x) {
                maxHeap.add(y - x); // new stone with weight y-x
            }
        }

        // Return last stone or 0
        return maxHeap.isEmpty() ? 0 : maxHeap.peek();
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        int stones1[] = {2, 3, 6, 2, 4};
        System.out.println("Output 1: " + sol.lastStoneWeight(stones1));

        int stones2[] = {1, 2};
        System.out.println("Output 2: " + sol.lastStoneWeight(stones2));
    }
}
