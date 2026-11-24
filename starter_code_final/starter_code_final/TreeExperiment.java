import java.util.List;
import java.time.LocalDateTime;

public class TreeExperiment {
    public static void main(String[] args) {
        runExperiment("Ordering A - chronological", EventData.chronological());
        runExperiment("Ordering B", EventData.orderingB());
        runExperiment("Ordering C", EventData.orderingC());

        // Small examples of the supplied operations. You may adapt this code for your experiment.
        EventTree demo = buildTree(EventData.orderingC());
        FestivalEvent extra = new Performance("X1", "Late Addition",
                EventData.chronological().getFirst().getStartTime().plusMinutes(15),
                30, 80, "Acoustic Stage", "Guest Artist");
        demo.add(extra);
        demo.remove(extra);
    }

    private static EventTree buildTree(List<FestivalEvent> events) {
        EventTree tree = new EventTree();
        for (FestivalEvent event : events) tree.add(event);
        return tree;
    }

    private static void runExperiment(String label, List<FestivalEvent> events) {
        EventTree tree = buildTree(events);
        System.out.println("\n=== " + label + " ===");
        System.out.println("Size: " + tree.size());
        System.out.println("Height: " + tree.height()); // TODO will be meaningful after Task 2a
        System.out.println(tree.sideways());


        FestivalEvent target = EventData.chronological().getLast();
        FestivalEvent target2 = EventData.chronological().get(0); //events in chronological list
        FestivalEvent target3 = EventData.chronological().get(7);
        LocalDateTime notScheduled = EventData.chronological().getLast().getStartTime().plusMinutes(15); //non-existent event

        EventTree.SearchResult result = tree.find(target3.getStartTime(), target3.getTitle());
        EventTree.SearchResult nonScheduledResult = tree.find(notScheduled, "Not Scheduled");
        //System.out.println("Example search for " + target3.getTitle() +": nodes visited = " + result.nodesVisited());

        System.out.println("Test search for Not Scheduled" + ": nodes visited = " + nonScheduledResult.nodesVisited());
        //print statement used for non-existent child

    }
}
