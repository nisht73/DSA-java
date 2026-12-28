import java.util.*;
import java.util.PriorityQueue;

class priorityQ {
    static class Student implements Comparable<Student> { //overriding
        String name;
        int rank;

        public Student(String name, int rank){
            this.name = name;
            this.rank = rank;
        }
        @Override 
        public int compareTo(Student s2) {
            return this.rank - s2.rank;
        }
    } 
    public static void main(String[] args) {
        PriorityQueue<Student> pq = new PriorityQueue<>();

        pq.add(new Student("A", 4));
        pq.add(new Student("B", 13));
        pq.add(new Student("C", 200));
        pq.add(new Student("D", 6000));

        // PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());

        // pq.add(3);
        // pq.add(4);
        // pq.add(1);
        // pq.add(7);
        while (!pq.isEmpty()) {
            System.out.println(pq.peek().name + "->" + pq.peek().rank);
            pq.remove();
        }
    }
}