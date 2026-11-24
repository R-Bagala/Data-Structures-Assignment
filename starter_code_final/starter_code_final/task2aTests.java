import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDateTime;

public class task2aTests {
    private Performance newEvent (String title, int hour) {
        return new Performance(title, title, LocalDateTime.of(2026, 4, 2, hour, 0),
                50,150,"Main Stage", "artist1");
    }

    @Test
    void treeOfHeight0()
    {
        EventTree testTree = new EventTree();
        assertEquals(0, testTree.height());
    }

    @Test
    void treeOfHeight3()
    {
        EventTree testTree = new EventTree();
        testTree.add(newEvent("Event1", 4));
        testTree.add(newEvent("Event2", 1));
        testTree.add(newEvent("Event3", 2));
        assertEquals(3, testTree.height());
    }

    @Test
    void treeOfHeight4()
    {
        EventTree testTree = new EventTree();
        testTree.add(newEvent("Event1", 4));
        testTree.add(newEvent("Event2", 1));
        testTree.add(newEvent("Event3", 2));
        testTree.add(newEvent("Event4", 3));
        assertEquals(4, testTree.height());
    }
}
