public class ConsoleEventPublisher implements EventPublisher {
    @Override
    public void publish(Object event) {
        System.out.println("[EVENT] " + event);
    }
}
