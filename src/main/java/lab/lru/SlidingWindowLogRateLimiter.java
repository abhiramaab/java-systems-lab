package lab.lru;

import java.util.ArrayDeque;
import java.util.Deque;

public class SlidingWindowLogRateLimiter {
    private final int maxRequests;
    private final long windowSizeNanos;
    private final Deque<Long> requestTimeStamps = new ArrayDeque<>();

    public SlidingWindowLogRateLimiter(int maxRequests, long windowSizeSeconds) {
        this.maxRequests = maxRequests;
        this.windowSizeNanos = windowSizeSeconds * 1_000_000_000L;
    }

    public synchronized boolean allowRequest() {
        long now = System.nanoTime();
        long cutoff = now - windowSizeNanos;

        while(!requestTimeStamps.isEmpty() && requestTimeStamps.peekFirst() <= cutoff) {
            requestTimeStamps.pollFirst();
        }

        if (requestTimeStamps.size() < maxRequests) {
            requestTimeStamps.addLast(now);
            return true;
        }
        return false;
    }
}
