import junit.framework.TestCase;

public class ScoreObserverTest extends TestCase {

    public void setUp() throws Exception {
        super.setUp();
    }

    public void tearDown() throws Exception {
    }

    public void testGetRedCount() {
        ScoreObserver scori = new ScoreObserver(new ScoreSubject());
        int mu = scori.getRedCount();
        assertEquals(0, mu);

    }

    public void testGetWhiteCount() {
        ScoreObserver scori = new ScoreObserver(new ScoreSubject());
        int mu = scori.getWhiteCount();
        assertEquals(0, mu);

    }

    public void testUpdate() {

    }
}