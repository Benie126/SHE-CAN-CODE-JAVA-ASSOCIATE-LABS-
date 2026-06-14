import java.util.*;

public class CollectionBenchmark {

    public static void main(String[] args) {

        int size = 1000;

        List<String> arrayList = new ArrayList<>();
        List<String> linkedList = new LinkedList<>();
        Set<String> hashSet = new HashSet<>();
        Set<String> treeSet = new TreeSet<>();

        // INSERTION BENCHMARK

        long start, end;

        start = System.nanoTime();
        for (int i = 0; i < size; i++) {
            arrayList.add("P" + i);
        }
        end = System.nanoTime();
        System.out.println("ArrayList insertion: " + (end - start));

        start = System.nanoTime();
        for (int i = 0; i < size; i++) {
            linkedList.add("P" + i);
        }
        end = System.nanoTime();
        System.out.println("LinkedList insertion: " + (end - start));

        start = System.nanoTime();
        for (int i = 0; i < size; i++) {
            hashSet.add("P" + i);
        }
        end = System.nanoTime();
        System.out.println("HashSet insertion: " + (end - start));

        start = System.nanoTime();
        for (int i = 0; i < size; i++) {
            treeSet.add("P" + i);
        }
        end = System.nanoTime();
        System.out.println("TreeSet insertion: " + (end - start));

        // LOOKUP BENCHMARK

        String target = "P500";

        start = System.nanoTime();
        arrayList.contains(target);
        end = System.nanoTime();
        System.out.println("ArrayList lookup: " + (end - start));

        start = System.nanoTime();
        linkedList.contains(target);
        end = System.nanoTime();
        System.out.println("LinkedList lookup: " + (end - start));

        start = System.nanoTime();
        hashSet.contains(target);
        end = System.nanoTime();
        System.out.println("HashSet lookup: " + (end - start));

        start = System.nanoTime();
        treeSet.contains(target);
        end = System.nanoTime();
        System.out.println("TreeSet lookup: " + (end - start));

        // ITERATION BENCHMARK

        start = System.nanoTime();
        for (String s : arrayList) {}
        end = System.nanoTime();
        System.out.println("ArrayList iteration: " + (end - start));

        start = System.nanoTime();
        for (String s : linkedList) {}
        end = System.nanoTime();
        System.out.println("LinkedList iteration: " + (end - start));

        start = System.nanoTime();
        for (String s : hashSet) {}
        end = System.nanoTime();
        System.out.println("HashSet iteration: " + (end - start));

        start = System.nanoTime();
        for (String s : treeSet) {}
        end = System.nanoTime();
        System.out.println("TreeSet iteration: " + (end - start));
    }
}
