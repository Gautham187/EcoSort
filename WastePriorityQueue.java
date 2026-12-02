import java.util.Comparator;
import java.util.PriorityQueue;

public class WastePriorityQueue {

    private PriorityQueue<WastePoint> queue;

    public WastePriorityQueue() {

        queue = new PriorityQueue<>(
            Comparator.comparingInt(
                WastePoint::getWasteLevel
            ).reversed()
        );
    }

    public void addWastePoint(WastePoint point) {
        queue.add(point);
    }

    public WastePoint getNextWastePoint() {
        return queue.poll();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public void clear() {
        queue.clear();
    }
}