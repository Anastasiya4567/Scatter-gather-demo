import java.util.List;
import java.util.concurrent.CompletableFuture;

// Orchestrator class
public class PartyPlanner {

    private final PartyService partyService;

    public PartyPlanner(PartyService partyService) {
        this.partyService = partyService;
    }

    public CompletableFuture<List<String>> prepareParty() {
        // SCATTER
        CompletableFuture<String> siblings = partyService.inviteSiblings();
        CompletableFuture<String> schoolFriends = partyService.inviteSchoolFriends();
        CompletableFuture<String> neighbours = partyService.inviteNeighbours();

        // GATHER
        return CompletableFuture
                .allOf(siblings, schoolFriends, neighbours)
                .thenApply(v -> List.of(
                                siblings.join(),
                                schoolFriends.join(),
                                neighbours.join())
                );
    }
}
