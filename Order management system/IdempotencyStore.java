public interface IdempotencyStore {
    boolean exists(String key);
    void record(String key);
}
