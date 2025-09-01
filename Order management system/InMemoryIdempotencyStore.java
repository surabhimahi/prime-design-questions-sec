import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryIdempotencyStore implements IdempotencyStore {
    private final Set<String> keys = ConcurrentHashMap.newKeySet();

    @Override
    public boolean exists(String key) {
        return keys.contains(key);
    }

    @Override
    public void record(String key) {
        keys.add(key);
    }
}
