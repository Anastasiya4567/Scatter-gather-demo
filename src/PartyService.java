import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;

// Worker class
public class PartyService {

    private final ExecutorService executor;

    public PartyService(ExecutorService executor) {
        this.executor = executor;
    }

    public CompletableFuture<String> inviteSiblings() {
        return CompletableFuture.supplyAsync(() -> {
            sleep(700);
            return "Siblings invited";
        }, executor);
    }

    public CompletableFuture<String> inviteSchoolFriends() {
        return CompletableFuture.supplyAsync(() -> {
            sleep(900);
            return "School friends invited";
        }, executor);
    }

    public CompletableFuture<String> inviteNeighbours() {
        return CompletableFuture.supplyAsync(() -> {
            sleep(600);
            return "Neighbours invited";
        }, executor);
    }

    private void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Task interrupted", e);
        }
    }
}
