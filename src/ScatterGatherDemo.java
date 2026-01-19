import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ScatterGatherDemo {

    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(3);
        PartyService service = new PartyService(executor);
        PartyPlanner planner = new PartyPlanner(service);

        planner.prepareParty()
                .thenAccept(results -> {
                    System.out.println("=== All party guests invited! ===");
                    results.forEach(System.out::println);
                })
                .join();

        executor.shutdown();
    }
}
