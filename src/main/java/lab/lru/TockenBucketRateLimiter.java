package lab.lru;

public class TockenBucketRateLimiter {
    private final long maxTokens;
    private final double refillRatePerSecond;

    private double currentTockens;
    private long lastRefillNanos;

    public TockenBucketRateLimiter(long maxTokens, double refillRatePerSecond) {
        this.maxTokens = maxTokens;
        this.refillRatePerSecond = refillRatePerSecond;
        this.currentTockens = maxTokens;
        this.lastRefillNanos = System.nanoTime();
    }

    public synchronized boolean allowRequest() {
        refill();
        if (currentTockens >= 1.0){
            currentTockens -= 1.0;
            return true;
        }
        return false;
    }

    private void refill(){
        long now = System.nanoTime();
        double elapsedSeconds = (now - lastRefillNanos) / 1_000_000_000.0;
        double tokensToAdd = elapsedSeconds * refillRatePerSecond;

        if (tokensToAdd > 0) {
            currentTockens = Math.min(maxTokens, currentTockens + tokensToAdd);
            lastRefillNanos = now;
        }
    }
}
