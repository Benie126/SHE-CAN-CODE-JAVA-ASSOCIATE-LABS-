import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.locks.ReentrantLock;

public class OrderBook {

    private ConcurrentLinkedQueue<Order> buyOrders = new ConcurrentLinkedQueue<>();
    private ConcurrentLinkedQueue<Order> sellOrders = new ConcurrentLinkedQueue<>();

    private ReentrantLock lock = new ReentrantLock();

    private int matchedOrders = 0;

    public void addOrder(Order order) {

        lock.lock();
        try {
            if (order.getType().equals("BUY")) {
                buyOrders.add(order);
            } else {
                sellOrders.add(order);
            }
        } finally {
            lock.unlock();
        }
    }

    public void matchOrders() {

        lock.lock();
        try {
            while (!buyOrders.isEmpty() && !sellOrders.isEmpty()) {

                Order buy = buyOrders.poll();
                Order sell = sellOrders.poll();

                System.out.println("Matched " + buy.getId() +
                        " with " + sell.getId());

                matchedOrders++;
            }
        } finally {
            lock.unlock();
        }
    }

    public MatchResult matchOrdersWithResult() {

        int matched = 0;

        lock.lock();
        try {
            while (!buyOrders.isEmpty() && !sellOrders.isEmpty()) {
                buyOrders.poll();
                sellOrders.poll();
                matched++;
            }
        } finally {
            lock.unlock();
        }

        return new MatchResult(matched);
    }

    public int getBuyCount() {
        return buyOrders.size();
    }

    public int getSellCount() {
        return sellOrders.size();
    }

    public int getMatchedOrders() {
        return matchedOrders;
    }
}