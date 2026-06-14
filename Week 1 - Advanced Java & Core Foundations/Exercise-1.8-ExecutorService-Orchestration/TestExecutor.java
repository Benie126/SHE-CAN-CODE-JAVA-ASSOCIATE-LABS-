import java.util.concurrent.*;

public class TestExecutor {

    public static void main(String[] args) {

        double totalThroughput = 0;

        for (int run = 1; run <= 5; run++) {

            OrderBook orderBook = new OrderBook();

            // Add test data
            for (int i = 1; i <= 1000; i++) {
                orderBook.addOrder(new Order("B" + i, "BUY"));
                orderBook.addOrder(new Order("S" + i, "SELL"));
            }

            ExecutorService executor =
                    Executors.newFixedThreadPool(
                            Runtime.getRuntime().availableProcessors()
                    );

            long start = System.nanoTime();

            Future<MatchResult> future =
                    executor.submit(() -> orderBook.matchOrdersWithResult());

            try {

                MatchResult result = future.get();

                long end = System.nanoTime();

                double seconds =
                        (end - start) / 1_000_000_000.0;

                double throughput =
                        result.getMatchedCount() / seconds;

                totalThroughput += throughput;

                System.out.println("Run " + run +
                        ": " + result.getMatchedCount() +
                        " orders matched");

                System.out.printf("Throughput: %.2f orders/sec%n", throughput);

            } catch (InterruptedException e) {
                System.out.println("Interrupted: " + e.getMessage());

            } catch (ExecutionException e) {
                System.out.println("Execution error: " +
                        e.getCause().getMessage());
            }

            executor.shutdown();
        }

        System.out.printf("%nAverage Throughput: %.2f orders/sec%n",
                totalThroughput / 5);
    }
}