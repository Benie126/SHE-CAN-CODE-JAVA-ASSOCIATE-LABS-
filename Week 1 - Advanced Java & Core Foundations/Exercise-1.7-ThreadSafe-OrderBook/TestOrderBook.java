public class TestOrderBook {

    public static void main(String[] args) throws InterruptedException {

        OrderBook orderBook = new OrderBook();

        Thread[] buyers = new Thread[10];
        Thread[] sellers = new Thread[10];

        // 10 buyer threads
        for (int i = 0; i < 10; i++) {

            final int id = i;

            buyers[i] = new Thread(() -> {

                for (int j = 1; j <= 10; j++) {
                    orderBook.addOrder(
                            new Order("B" + id + "-" + j, "BUY"));
                }

            });

            buyers[i].start();
        }

        // 10 seller threads
        for (int i = 0; i < 10; i++) {

            final int id = i;

            sellers[i] = new Thread(() -> {

                for (int j = 1; j <= 10; j++) {
                    orderBook.addOrder(
                            new Order("S" + id + "-" + j, "SELL"));
                }

            });

            sellers[i].start();
        }

        // wait for all threads to finish
        for (Thread buyer : buyers) {
            buyer.join();
        }

        for (Thread seller : sellers) {
            seller.join();
        }

        orderBook.matchOrders();

        System.out.println("\nSummary");
        System.out.println("Matched Orders: "
                + orderBook.getMatchedOrders());

        System.out.println("Remaining Buy Orders: "
                + orderBook.getBuyCount());

        System.out.println("Remaining Sell Orders: "
                + orderBook.getSellCount());

        if (orderBook.getBuyCount()
                + orderBook.getSellCount()
                + (orderBook.getMatchedOrders() * 2)
                == 200) {

            System.out.println("No orders were lost.");

        } else {

            System.out.println("Orders were lost.");
        }
    }
}