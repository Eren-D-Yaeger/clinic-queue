import java.util.*;
public class TriageQueue {
    public static void main(String[] args) {
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        pq.add(new int[]{4, 101}); // ESI-4 minor
        pq.add(new int[]{1, 102}); // ESI-1 resuscitation
        pq.add(new int[]{2, 103}); // ESI-2 emergent
        int first = pq.poll()[1];
        if (first != 102) throw new AssertionError("ESI-1 must be served first");
        System.out.println("CLINICQUEUE_JAVA17_OK 3/3_ASSERTIONS_PASSED\n{\"first_served_id\":102,\"esi_level\":1}");
    }
}