// CollectionsTour.java — the STL -> Collections workhorses.
import java.util.*;

public class CollectionsTour {
    public static void main(String[] args) {
        // List (≈ std::vector)
        List<Integer> list = new ArrayList<>(List.of(5, 3, 8, 1));
        list.sort(Comparator.naturalOrder());
        System.out.println("sorted list: " + list);

        // Map idioms (≈ std::unordered_map)
        Map<String, Integer> freq = new HashMap<>();
        for (String w : "a b a c b a".split(" "))
            freq.merge(w, 1, Integer::sum);            // frequency count
        System.out.println("freq: " + freq);

        Map<Character, List<String>> byFirst = new HashMap<>();
        for (String w : List.of("apple", "ant", "bee"))
            byFirst.computeIfAbsent(w.charAt(0), k -> new ArrayList<>()).add(w);  // multimap
        System.out.println("grouped: " + byFirst);

        // ArrayDeque as BOTH stack and queue (prefer over Stack/LinkedList)
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(1); stack.push(2);
        System.out.println("stack pop:  " + stack.pop());    // 2 (LIFO)
        Deque<Integer> queue = new ArrayDeque<>();
        queue.offer(1); queue.offer(2);
        System.out.println("queue poll: " + queue.poll());   // 1 (FIFO)

        // PriorityQueue: MIN-heap by default (opposite of C++ priority_queue!)
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(List.of(5, 1, 3));
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        maxHeap.addAll(List.of(5, 1, 3));
        System.out.println("min peek: " + minHeap.peek() + ", max peek: " + maxHeap.peek());
    }
}
