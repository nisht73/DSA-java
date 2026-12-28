
package Heaps;

import java.util.ArrayList;

public class Heap {

    static class heap {
        ArrayList<Integer> arr = new ArrayList<>();

        // Add element
        public void add(int data) {
            arr.add(data);

            int x = arr.size() - 1;
            int par = (x - 1) / 2;

            while (x > 0 && arr.get(x) < arr.get(par)) {

                int temp = arr.get(x);
                arr.set(x, arr.get(par));
                arr.set(par, temp);

                x = par;
                par = (x - 1) / 2;
            }
        }

        // Get minimum element
        public int peek() {
            return arr.get(0);
        }

        // Heapify
        private void Heapify(int i) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;

            int minIdx = i;

            if (left < arr.size() &&
                arr.get(minIdx) > arr.get(left)) {
                minIdx = left;
            }

            if (right < arr.size() &&
                arr.get(minIdx) > arr.get(right)) {
                minIdx = right;
            }

            if (minIdx != i) {

                int temp = arr.get(i);
                arr.set(i, arr.get(minIdx));
                arr.set(minIdx, temp);

                Heapify(minIdx);
            }
        }

        // Remove minimum element
        public int remove() {

            if (arr.isEmpty()) {
                throw new IllegalStateException("Heap is empty");
            }

            int data = arr.get(0);

            // Step 1: Swap root and last element
            int temp = arr.get(0);
            arr.set(0, arr.get(arr.size() - 1));
            arr.set(arr.size() - 1, temp);

            // Step 2: Remove last element
            arr.remove(arr.size() - 1);

            // Step 3: Heapify
            if (!arr.isEmpty()) {
                Heapify(0);
            }

            return data;
        }

        public boolean isEmpty() {
            return arr.size() == 0;
        }
    }

    public static void main(String[] args) {

        heap h = new heap();

        h.add(5);
        h.add(4);
        h.add(7);
        h.add(8);

        while (!h.isEmpty()) {
            System.out.println(h.peek());
            h.remove();
        }
    }
}
